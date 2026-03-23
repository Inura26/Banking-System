package com.mycompany.banking_system;

public abstract class AccountDecorator implements Account {
    protected Account decoratedAccount;

    public AccountDecorator(Account decoratedAccount) {
        this.decoratedAccount = decoratedAccount;
    }

    @Override
    public void deposit(double amount) {
        decoratedAccount.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        decoratedAccount.withdraw(amount);
    }

    @Override
    public double getBalance() {
        return decoratedAccount.getBalance();
    }

    @Override
    public String getAccountDetails() {
        return decoratedAccount.getAccountDetails();
    }

    @Override
    public Customer getCustomer() {
        return decoratedAccount.getCustomer();
    }
}
