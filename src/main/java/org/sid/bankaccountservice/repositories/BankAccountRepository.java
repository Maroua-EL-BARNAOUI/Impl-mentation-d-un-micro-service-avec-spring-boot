package org.sid.bankaccountservice.repositories;

import org.sid.bankaccountservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring Data JPA fournit les opérations de persistance des comptes.
public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
}
