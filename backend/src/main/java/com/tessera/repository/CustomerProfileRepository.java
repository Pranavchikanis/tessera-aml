package com.tessera.repository;

import com.tessera.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Long>, JpaSpecificationExecutor<CustomerProfile> {
    Optional<CustomerProfile> findByNationalId(String nationalId);
    List<CustomerProfile> findByIsGoldenRecordTrue();
    List<CustomerProfile> findByIsGoldenRecordTrueAndResolutionProcessedFalse();
}
