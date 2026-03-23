package com.mycompany.banking_system;

public class SavingsAccount implements Account {
    private double balance;
    private final double interestRate = 0.05;
    private Customer customer;

    public SavingsAccount(Customer customer, double initialDeposit) {
        this.customer = customer;
        this.balance = initialDeposit;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " (Savings)");
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance in Savings!");
        }
    }

    @Override
    public double getBalance() {
        return balance + (balance * interestRate);
    }

    @Override
    public String getAccountDetails() {
        return "Savings Account (5% Interest) - Customer: [" + customer.getName() + "]";
    }

    @Override
    public Customer getCustomer() {
        return customer;
    }
}
