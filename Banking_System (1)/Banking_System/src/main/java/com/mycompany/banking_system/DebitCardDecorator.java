package com.mycompany.banking_system;

public class DebitCardDecorator extends AccountDecorator {
    public DebitCardDecorator(Account decoratedAccount) {
        super(decoratedAccount);
    }

    @Override
    public String getAccountDetails() {
        return super.getAccountDetails() + " [Debit Card]";
    }
}
