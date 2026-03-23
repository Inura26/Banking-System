package com.mycompany.banking_system;

public class InternetBankingDecorator extends AccountDecorator {
    public InternetBankingDecorator(Account decoratedAccount) {
        super(decoratedAccount);
    }

    @Override
    public String getAccountDetails() {
        return super.getAccountDetails() + " [Internet Banking]";
    }
}
