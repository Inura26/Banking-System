package com.mycompany.banking_system;

public class SMSDecorator extends AccountDecorator {
    public SMSDecorator(Account decoratedAccount) {
        super(decoratedAccount);
    }

    @Override
    public void withdraw(double amount) {
        super.withdraw(amount);
        System.out.println("SMS notification sent for withdrawal of " + amount);
    }

    @Override
    public String getAccountDetails() {
        return super.getAccountDetails() + " [SMS Alerts]";
    }
}
