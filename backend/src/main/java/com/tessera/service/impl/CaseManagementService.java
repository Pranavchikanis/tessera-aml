package com.tessera.service.impl;

import com.tessera.dto.*;
import com.tessera.entity.*;
import com.tessera.repository.*;
import lombok.RequiredArgsConstructor;
import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CaseManagementService {

    private final InvestigationCaseRepository caseRepository;
    private final CaseNoteRepository caseNoteRepository;
    private final CaseEvidenceRepository caseEvidenceRepository;
    private final SystemUserRepository userRepository;
    private final TransactionLogRepository transactionLogRepository;

    // OWASP Sanitizer Policy
    private static final PolicyFactory SANITIZER_POLICY = new HtmlPolicyBuilder()
            .allowElements("b", "i", "u", "strong", "em", "p", "div", "br", "ul", "ol", "li", "a", "span")
            .allowAttributes("href").onElements("a")
            .allowStandardUrlProtocols()
            .allowAttributes("style", "class").onElements("span", "p", "div")
            .toFactory();

    @Transactional
    public InvestigationCaseDTO createCase(CreateCaseRequest request, String userEmail) {
        SystemUser user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        InvestigationCase newCase = InvestigationCase.builder()
                .caseReference("CASE-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .title(request.getTitle())
                .status("NEW")
                .priority(request.getPriority())
                .assignedUser(user)
                .version(0L)
                .build();

        newCase = caseRepository.save(newCase);
        return mapToDTO(newCase);
    }

    @Transactional(readOnly = true)
    public List<InvestigationCaseDTO> getAllCases() {
        return caseRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public InvestigationCaseDTO getCase(Long id) {
        InvestigationCase invCase = caseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Case not found"));
        return mapToDTO(invCase);
    }

    @Transactional
    public InvestigationCaseDTO updateCaseStatus(Long id, String newStatus, String userEmail, String userRole) {
        InvestigationCase invCase = caseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Case not found"));

        if ("CLOSED".equals(invCase.getStatus())) {
            throw new RuntimeException("Cannot modify a closed case");
        }

        if ("CLOSED".equals(newStatus) && !userRole.equals("ROLE_ADMIN")) {
            throw new RuntimeException("Only supervisors/admins can close a case");
        }

        invCase.setStatus(newStatus);
        
        if ("CLOSED".equals(newStatus)) {
            invCase.setSarApprovedAt(LocalDateTime.now());
        }

        invCase = caseRepository.save(invCase);
        return mapToDTO(invCase);
    }

    @Transactional
    public CaseNoteDTO addNote(Long caseId, AddNoteRequest request, String userEmail) {
        InvestigationCase invCase = caseRepository.findById(caseId)
                .orElseThrow(() -> new RuntimeException("Case not found"));

        if ("CLOSED".equals(invCase.getStatus())) {
            throw new RuntimeException("Cannot add notes to a closed case");
        }

        SystemUser author = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Sanitize incoming HTML
        String sanitizedHtml = SANITIZER_POLICY.sanitize(request.getNoteText());

        CaseNote note = CaseNote.builder()
                .investigationCase(invCase)
                .author(author)
                .noteText(sanitizedHtml)
                .noteTimestamp(LocalDateTime.now())
                .build();

        note = caseNoteRepository.save(note);
        return mapNoteToDTO(note);
    }

    @Transactional
    public CaseEvidenceDTO addEvidence(Long caseId, AddEvidenceRequest request) {
        InvestigationCase invCase = caseRepository.findById(caseId)
                .orElseThrow(() -> new RuntimeException("Case not found"));

        if ("CLOSED".equals(invCase.getStatus())) {
            throw new RuntimeException("Cannot add evidence to a closed case");
        }

        CaseEvidence evidence = CaseEvidence.builder()
                .investigationCase(invCase)
                .fileUrl(request.getFileUrl() != null ? request.getFileUrl() : "")
                .description(request.getDescription())
                .build();

        if (request.getTransactionIds() != null && !request.getTransactionIds().isEmpty()) {
            List<TransactionLog> txs = transactionLogRepository.findAllById(request.getTransactionIds());
            evidence.setTaggedTransactions(txs);
        }

        evidence = caseEvidenceRepository.save(evidence);
        return mapEvidenceToDTO(evidence);
    }

    private InvestigationCaseDTO mapToDTO(InvestigationCase invCase) {
        return InvestigationCaseDTO.builder()
                .id(invCase.getId())
                .caseReference(invCase.getCaseReference())
                .title(invCase.getTitle())
                .status(invCase.getStatus())
                .priority(invCase.getPriority())
                .assignedUserEmail(invCase.getAssignedUser().getEmail())
                .sarApprovedAt(invCase.getSarApprovedAt())
                .version(invCase.getVersion())
                .createdAt(invCase.getCreatedAt())
                .notes(invCase.getNotes().stream().map(this::mapNoteToDTO).collect(Collectors.toList()))
                .evidences(invCase.getEvidences().stream().map(this::mapEvidenceToDTO).collect(Collectors.toList()))
                .build();
    }

    private CaseNoteDTO mapNoteToDTO(CaseNote note) {
        return CaseNoteDTO.builder()
                .id(note.getId())
                .authorEmail(note.getAuthor().getEmail())
                .noteText(note.getNoteText())
                .noteTimestamp(note.getNoteTimestamp())
                .build();
    }

    private CaseEvidenceDTO mapEvidenceToDTO(CaseEvidence evidence) {
        return CaseEvidenceDTO.builder()
                .id(evidence.getId())
                .fileUrl(evidence.getFileUrl())
                .description(evidence.getDescription())
                .taggedTransactionIds(evidence.getTaggedTransactions().stream()
                        .map(TransactionLog::getTransactionReference)
                        .collect(Collectors.toList()))
                .build();
    }
}
