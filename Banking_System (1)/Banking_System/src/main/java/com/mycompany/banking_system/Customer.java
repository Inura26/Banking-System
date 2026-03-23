package com.mycompany.banking_system;

public class Customer {
    private String name;
    private String address;
    private String dob;
    private String idNumber;
    private String contactNumber;
    private boolean termsAgreed;

    public Customer(String name, String address, String dob, String idNumber, String contactNumber, boolean termsAgreed) {
        this.name = name;
        this.address = address;
        this.dob = dob;
        this.idNumber = idNumber;
        this.contactNumber = contactNumber;
        this.termsAgreed = termsAgreed;
    }

    public String getName() { return name; }
    public String getIdNumber() { return idNumber; }

    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + idNumber + ", Terms Agreed: " + termsAgreed;
    }
}
