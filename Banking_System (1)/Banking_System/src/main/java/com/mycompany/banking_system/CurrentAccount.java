package com.mycompany.banking_system;

public class CurrentAccount implements Account {
    private double balance;
    private Customer customer;

    public CurrentAccount(Customer customer, double initialDeposit) {
        this.customer = customer;
        this.balance = initialDeposit;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " (Current)");
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance in Current!");
        }
    }

    @Override
    public double getBalance() { return balance; }

    @Override
    public String getAccountDetails() {
        return "Current Account - Customer: [" + customer.getName() + "]";
    }

    @Override
    public Customer getCustomer() { return customer; }
}
