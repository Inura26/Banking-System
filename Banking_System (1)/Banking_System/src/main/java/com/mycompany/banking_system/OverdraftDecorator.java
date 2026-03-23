package com.mycompany.banking_system;

public class OverdraftDecorator extends AccountDecorator {
    private final double limit = 500.0;

    public OverdraftDecorator(Account decoratedAccount) {
        super(decoratedAccount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= (decoratedAccount.getBalance() + limit)) {
            System.out.println("Using Overdraft Protection.");
            decoratedAccount.withdraw(amount);
        } else {
            System.out.println("Exceeds Overdraft Limit.");
        }
    }

    @Override
    public String getAccountDetails() {
        return super.getAccountDetails() + " [Overdraft]";
    }
}
