package org.sid.bankaccountservice.repositories;

import org.junit.jupiter.api.Test;
import org.sid.bankaccountservice.entities.BankAccount;
import org.sid.bankaccountservice.enums.AccountType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.Instant;
import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BankAccountRepositoryTest {

    @Autowired
    private BankAccountRepository repository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void enregistreEtRelitUnCompte() {
        BankAccount compte = BankAccount.builder()
                .id("compte-1")
                .createdAt(Date.from(Instant.parse("2026-01-01T12:00:00Z")))
                .balance(1500.0)
                .currency("MAD")
                .type(AccountType.CURRENT_ACCOUNT)
                .build();

        repository.saveAndFlush(compte);
        // Vide le contexte JPA pour que la lecture passe par la base H2.
        entityManager.clear();

        assertThat(repository.findById(compte.getId())).hasValueSatisfying(compteRelu -> {
            assertThat(compteRelu.getId()).isEqualTo(compte.getId());
            assertThat(compteRelu.getCreatedAt().toInstant()).isEqualTo(compte.getCreatedAt().toInstant());
            assertThat(compteRelu.getBalance()).isEqualTo(compte.getBalance());
            assertThat(compteRelu.getCurrency()).isEqualTo(compte.getCurrency());
            assertThat(compteRelu.getType()).isEqualTo(compte.getType());
        });
    }
}
