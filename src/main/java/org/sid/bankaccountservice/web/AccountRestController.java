package org.sid.bankaccountservice.web;

import lombok.AllArgsConstructor;
import org.sid.bankaccountservice.entities.BankAccount;
import org.sid.bankaccountservice.repositories.BankAccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bankAccounts")
@AllArgsConstructor
public class AccountRestController {
    private final BankAccountRepository bankAccountRepository;

    @GetMapping
    public List<BankAccount> bankAccounts() {
        return bankAccountRepository.findAll();
    }

    @GetMapping("/{id}")
    public BankAccount bankAccount(@PathVariable String id) {
        return bankAccountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte introuvable"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BankAccount save(@RequestBody BankAccount bankAccount) {
        // Le serveur attribue l'identifiant et la date de création.
        bankAccount.setId(UUID.randomUUID().toString());
        bankAccount.setCreatedAt(new Date());
        return bankAccountRepository.save(bankAccount);
    }

    @PutMapping("/{id}")
    @Transactional
    public BankAccount update(@PathVariable String id, @RequestBody BankAccount bankAccount) {
        // JPA persiste les modifications du compte chargé à la fin de la transaction.
        BankAccount existingAccount = bankAccount(id);
        existingAccount.setBalance(bankAccount.getBalance());
        existingAccount.setCurrency(bankAccount.getCurrency());
        existingAccount.setType(bankAccount.getType());
        return existingAccount;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void delete(@PathVariable String id) {
        bankAccountRepository.delete(bankAccount(id));
    }
}
