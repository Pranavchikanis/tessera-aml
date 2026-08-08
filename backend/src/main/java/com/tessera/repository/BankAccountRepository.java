package com.tessera.repository;

import com.tessera.entity.BankAccount;
import com.tessera.entity.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    Optional<BankAccount> findByAccountNumber(String accountNumber);

    @Modifying
    @Query("UPDATE BankAccount b SET b.customer = :newCustomer WHERE b.customer = :oldCustomer")
    void reassignCustomer(@Param("oldCustomer") CustomerProfile oldCustomer, @Param("newCustomer") CustomerProfile newCustomer);
}
