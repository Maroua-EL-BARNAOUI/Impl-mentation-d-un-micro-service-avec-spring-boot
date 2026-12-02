package org.sid.bankaccountservice.web;

import lombok.AllArgsConstructor;
import org.sid.bankaccountservice.dto.BankAccountRequestDTO;
import org.sid.bankaccountservice.dto.BankAccountResponseDTO;
import org.sid.bankaccountservice.service.AccountService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.Date;
import java.util.List;

@Controller
@AllArgsConstructor
public class BankAccountGraphQLController {
    private final AccountService accountService;

    @QueryMapping
    public List<BankAccountResponseDTO> accountsList() {
        return accountService.listAccounts();
    }

    @QueryMapping
    public BankAccountResponseDTO bankAccountById(@Argument("id") String id) {
        return accountService.getAccount(id);
    }

    @MutationMapping
    public BankAccountResponseDTO addAccount(@Argument("bankAccount") BankAccountRequestDTO bankAccount) {
        return accountService.addAccount(bankAccount);
    }

    @MutationMapping
    public BankAccountResponseDTO updateAccount(@Argument("id") String id,
                                                @Argument("bankAccount") BankAccountRequestDTO bankAccount) {
        return accountService.updateAccount(id, bankAccount);
    }

    @MutationMapping
    public boolean deleteAccount(@Argument("id") String id) {
        accountService.deleteAccount(id);
        return true;
    }

    @SchemaMapping(typeName = "BankAccount", field = "createdAt")
    public String createdAt(BankAccountResponseDTO bankAccount) {
        // GraphQL renvoie la date au format ISO 8601 lorsqu'elle est renseignée.
        Date createdAt = bankAccount.getCreatedAt();
        return createdAt == null ? null : createdAt.toInstant().toString();
    }
}
