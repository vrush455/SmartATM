package com.smartATM;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();

        accounts.put("101", new Account("101", "1234", "Vrushali", 25000));
        accounts.put("102", new Account("102", "2222", "Aarav", 18000));
        accounts.put("103", new Account("103", "3333", "Neha", 30000));
    }

    public Account authenticateUser(String userId, String pin) {
        Account account = accounts.get(userId);

        if (account != null && account.validatePin(pin)) {
            return account;
        }

        return null;
    }

    public Account getAccount(String userId) {
        return accounts.get(userId);
    }
}