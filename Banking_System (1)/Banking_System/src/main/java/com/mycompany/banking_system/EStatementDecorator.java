package com.mycompany.banking_system;

public class EStatementDecorator extends AccountDecorator {
    public EStatementDecorator(Account decoratedAccount) {
        super(decoratedAccount);
    }

    @Override
    public String getAccountDetails() {
        return super.getAccountDetails() + " + E-Statements";
    }
}
