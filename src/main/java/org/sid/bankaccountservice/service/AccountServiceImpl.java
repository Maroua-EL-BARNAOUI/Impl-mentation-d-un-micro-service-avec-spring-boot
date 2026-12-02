package org.sid.bankaccountservice.service;

import lombok.AllArgsConstructor;
import org.sid.bankaccountservice.dto.BankAccountRequestDTO;
import org.sid.bankaccountservice.dto.BankAccountResponseDTO;
import org.sid.bankaccountservice.entities.BankAccount;
import org.sid.bankaccountservice.mappers.BankAccountMapper;
import org.sid.bankaccountservice.repositories.BankAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final BankAccountRepository bankAccountRepository;
    private final BankAccountMapper bankAccountMapper;

    @Override
    @Transactional(readOnly = true)
    public List<BankAccountResponseDTO> listAccounts() {
        return bankAccountRepository.findAll().stream()
                .map(bankAccountMapper::fromBankAccount)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BankAccountResponseDTO getAccount(String id) {
        return bankAccountMapper.fromBankAccount(findAccount(id));
    }

    @Override
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO request) {
        BankAccount bankAccount = bankAccountMapper.fromBankAccountRequestDTO(request);
        // Le service attribue l'identifiant et la date de création.
        bankAccount.setId(UUID.randomUUID().toString());
        bankAccount.setCreatedAt(new Date());
        return bankAccountMapper.fromBankAccount(bankAccountRepository.save(bankAccount));
    }

    @Override
    public BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO request) {
        BankAccount bankAccount = findAccount(id);
        // JPA enregistre les changements du compte à la fin de la transaction.
        bankAccount.setBalance(request.getBalance());
        bankAccount.setCurrency(request.getCurrency());
        bankAccount.setType(request.getType());
        return bankAccountMapper.fromBankAccount(bankAccount);
    }

    @Override
    public void deleteAccount(String id) {
        bankAccountRepository.delete(findAccount(id));
    }

    private BankAccount findAccount(String id) {
        return bankAccountRepository.findById(id).orElseThrow(AccountNotFoundException::new);
    }
}
