package com.tessera.service.impl;

import com.tessera.entity.TransactionLog;
import com.tessera.repository.TransactionLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CsvExportService {
    private final TransactionLogRepository transactionLogRepository;

    public String generateLedgerCsv(Long customerId) {
        List<TransactionLog> txs = transactionLogRepository.findByCustomerId(customerId);
        StringBuilder sb = new StringBuilder();
        sb.append("Transaction ID,Date,Sender Account,Receiver Account,Amount\n");
        for (TransactionLog tx : txs) {
            sb.append(escapeSpecialCharacters(tx.getTransactionReference())).append(",")
              .append(tx.getTxTimestamp()).append(",")
              .append(escapeSpecialCharacters(tx.getSenderAccount().getAccountNumber())).append(",")
              .append(escapeSpecialCharacters(tx.getReceiverAccount().getAccountNumber())).append(",")
              .append(tx.getAmount()).append("\n");
        }
        return sb.toString();
    }

    private String escapeSpecialCharacters(String data) {
        if (data == null) return "";
        String escapedData = data.replaceAll("\\R", " ");
        if (data.contains(",") || data.contains("\"") || data.contains("'")) {
            data = data.replace("\"", "\"\"");
            escapedData = "\"" + data + "\"";
        }
        return escapedData;
    }
}
