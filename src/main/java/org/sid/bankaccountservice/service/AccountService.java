package org.sid.bankaccountservice.service;

import org.sid.bankaccountservice.dto.BankAccountRequestDTO;
import org.sid.bankaccountservice.dto.BankAccountResponseDTO;

import java.util.List;

public interface AccountService {
    List<BankAccountResponseDTO> listAccounts();

    BankAccountResponseDTO getAccount(String id);

    BankAccountResponseDTO addAccount(BankAccountRequestDTO request);

    BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO request);

    void deleteAccount(String id);
}
