package org.sid.bankaccountservice.mappers;

import org.sid.bankaccountservice.dto.BankAccountRequestDTO;
import org.sid.bankaccountservice.dto.BankAccountResponseDTO;
import org.sid.bankaccountservice.entities.BankAccount;
import org.springframework.stereotype.Component;

@Component
public class BankAccountMapper {

    public BankAccount fromBankAccountRequestDTO(BankAccountRequestDTO request) {
        return BankAccount.builder()
                .balance(request.getBalance())
                .currency(request.getCurrency())
                .type(request.getType())
                .build();
    }

    public BankAccountResponseDTO fromBankAccount(BankAccount bankAccount) {
        return BankAccountResponseDTO.builder()
                .id(bankAccount.getId())
                .createdAt(bankAccount.getCreatedAt())
                .balance(bankAccount.getBalance())
                .currency(bankAccount.getCurrency())
                .type(bankAccount.getType())
                .build();
    }
}
