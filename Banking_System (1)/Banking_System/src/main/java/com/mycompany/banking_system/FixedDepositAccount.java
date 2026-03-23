package com.mycompany.banking_system;

public class FixedDepositAccount implements Account {
    private double balance;
    private final double interestRate = 0.08;
    private Customer customer;

    public FixedDepositAccount(Customer customer, double initialDeposit) {
        this.customer = customer;
        this.balance = initialDeposit;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " (Fixed Deposit)");
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawals not allowed from Fixed Deposit until maturity.");
    }

    @Override
    public double getBalance() { return balance + (balance * interestRate); }

    @Override
    public String getAccountDetails() {
        return "Fixed Deposit Account (8% Interest) - Customer: [" + customer.getName() + "]";
    }

    @Override
    public Customer getCustomer() { return customer; }
}
