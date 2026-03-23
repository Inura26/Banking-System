package com.mycompany.banking_system;

public interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double getBalance();
    String getAccountDetails();
    Customer getCustomer();
}
