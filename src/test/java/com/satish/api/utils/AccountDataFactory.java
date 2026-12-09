package com.satish.api.utils;

import com.satish.api.models.Account;
import java.util.UUID;

public final class AccountDataFactory {
    private AccountDataFactory() {}
    public static Account newAccount() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        return new Account("PortfolioUser", "satish.portfolio." + unique + "@example.com", "DemoPass@123");
    }
}
