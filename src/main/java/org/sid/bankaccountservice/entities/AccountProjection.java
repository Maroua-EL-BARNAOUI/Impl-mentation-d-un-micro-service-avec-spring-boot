package org.sid.bankaccountservice.entities;

import org.sid.bankaccountservice.enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

// Sélectionne les champs renvoyés avec le paramètre projection=p1.
@Projection(types = BankAccount.class, name = "p1")
public interface AccountProjection {
    String getId();

    double getBalance();

    AccountType getType();
}
