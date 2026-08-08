package com.tessera.repository;

import com.tessera.entity.EntityMatchCandidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EntityMatchCandidateRepository extends JpaRepository<EntityMatchCandidate, Long> {
    List<EntityMatchCandidate> findByStatus(String status);
    Optional<EntityMatchCandidate> findBySourceProfileIdAndTargetProfileId(Long sourceProfileId, Long targetProfileId);
}
