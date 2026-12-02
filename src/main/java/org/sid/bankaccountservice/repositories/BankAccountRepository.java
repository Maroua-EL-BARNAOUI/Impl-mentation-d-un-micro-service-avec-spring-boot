package org.sid.bankaccountservice.repositories;

import org.sid.bankaccountservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// Spring Data REST expose les opérations du repository sous /api/bankAccounts.
@RepositoryRestResource(path = "bankAccounts", collectionResourceRel = "bankAccounts")
public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
}
