package com.mycompany.banking_system;

public class InterestService {
    public void applyInterest(Account account, double rate) {
        double interest = account.getBalance() * rate;
        account.deposit(interest);
        System.out.println("Interest applied: " + interest);
    }
}
