package com.mycompany.banking_system;

public class AccountFactory {
    public static Account createAccount(String type, Customer customer, double initialDeposit) {
        switch (type.toLowerCase()) {
            case "saving":
            case "savings":
                return new SavingsAccount(customer, initialDeposit);
            case "current":
                return new CurrentAccount(customer, initialDeposit);
            case "fixed deposit":
                return new FixedDepositAccount(customer, initialDeposit);
            default:
                throw new IllegalArgumentException("Unknown account type: " + type);
        }
    }
}
