package com.mycompany.banking_system;

import java.util.Scanner;

public class Banking_System {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account myAccount = null;

        System.out.println("========== Welcome to the Banking System ==========");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Add Service");
            System.out.println("5. View Details");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            if (choice == 1) {
                try {
                    System.out.print("Name: "); String name = scanner.nextLine();
                    System.out.print("Address: "); String address = scanner.nextLine();
                    System.out.print("DOB: "); String dob = scanner.nextLine();
                    System.out.print("ID: "); String id = scanner.nextLine();
                    System.out.print("Phone: "); String phone = scanner.nextLine();
                    System.out.print("Agree to terms? (yes/no): ");
                    if (!scanner.nextLine().equalsIgnoreCase("yes")) {
                        System.out.println("Must agree to terms.");
                        continue;
                    }

                    Customer customer = new Customer(name, address, dob, id, phone, true);
                    System.out.print("Type (Savings/Current/Fixed Deposit): ");
                    String type = scanner.nextLine();
                    System.out.print("Initial Deposit: ");
                    double dep = Double.parseDouble(scanner.nextLine());

                    myAccount = AccountFactory.createAccount(type, customer, dep);
                    System.out.println("Success!");
                } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
            } else if (choice >= 2 && choice <= 5) {
                if (myAccount == null) {
                    System.out.println("Open account first.");
                    continue;
                }
                System.out.print("Enter ID: ");
                if (!myAccount.getCustomer().getIdNumber().equals(scanner.nextLine())) {
                    System.out.println("Access Denied.");
                    continue;
                }

                if (choice == 2) {
                    System.out.print("Amount: ");
                    myAccount.deposit(Double.parseDouble(scanner.nextLine()));
                } else if (choice == 3) {
                    System.out.print("Amount: ");
                    myAccount.withdraw(Double.parseDouble(scanner.nextLine()));
                } else if (choice == 4) {
                    System.out.println("\n1. Debit Card\n2. Internet Banking\n3. SMS Alerts\n4. E-Statements\n5. Overdraft");
                    System.out.print("Service choice: ");
                    int sc = Integer.parseInt(scanner.nextLine());
                    String serviceName = "";
                    if (sc == 1) { myAccount = new DebitCardDecorator(myAccount); serviceName = "Debit Card"; }
                    else if (sc == 2) { myAccount = new InternetBankingDecorator(myAccount); serviceName = "Internet Banking"; }
                    else if (sc == 3) { myAccount = new SMSDecorator(myAccount); serviceName = "SMS Alerts"; }
                    else if (sc == 4) { myAccount = new EStatementDecorator(myAccount); serviceName = "E-Statements"; }
                    else if (sc == 5) { myAccount = new OverdraftDecorator(myAccount); serviceName = "Overdraft"; }
                    
                    if (!serviceName.isEmpty()) System.out.println("Service Added: " + serviceName);
                    else System.out.println("Invalid service.");
                } else if (choice == 5) {
                    System.out.println("\nDetails: " + myAccount.getCustomer());
                    System.out.println("Account: " + myAccount.getAccountDetails());
                    System.out.println("Balance: " + myAccount.getBalance());
                }
            } else if (choice == 6) {
                System.out.println("Exiting.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
