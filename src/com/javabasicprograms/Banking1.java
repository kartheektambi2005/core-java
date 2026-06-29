package com.javabasicprograms;

import java.util.Scanner;

class Employees {

    int balance = 0;
    int accNumber;
    String eName;
    String address;
    static String Bank = "SBI-Bank";

    
    Employees(int accno, String name, String addr) {
        accNumber = accno;
        eName = name;
        address = addr;
    }

    Employees(Employees e) {
        this.accNumber = e.accNumber;
        this.eName = e.eName;
        this.address = e.address;
        this.balance = e.balance;
    }

    void checkBalance() {
        System.out.println("Current Account Balance: " + balance);
    }

    void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited successfully.");
            System.out.println("Updated Balance: " + balance);
        } else {
            System.out.println("Amount must be greater than zero.");
        }
    }

    void withdraw(int amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println(amount + " withdrawn successfully.");
            System.out.println("Updated Balance: " + balance);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    void displayDetails() {
        System.out.println("Account Number : " + accNumber);
        System.out.println("Employee Name  : " + eName);
        System.out.println("Address        : " + address);
        System.out.println("Bank Name      : " + Bank);
        System.out.println("Balance        : " + balance);
    }
}

public class Banking1 {

    public static void main(String[] args) {

        Employees sai = new Employees(101, "Sai", "Hyderabad");
        Employees nivas = new Employees(102, "Nivas", "Kurnool");
        Employees akesh = new Employees(103, "Akesh", "Kakinada");
        Employees sraone = new Employees(104, "Sraone", "Vizag");

        // Copy Constructor Example
        Employees chithu = new Employees(sai);

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Banking");
            System.out.println("2. Help");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int option = sc.nextInt();

            switch (option) {

            case 1:

                System.out.println("\n==== Account Holders ====");
                System.out.println("1. Sai");
                System.out.println("2. Nivas");
                System.out.println("3. Akesh");
                System.out.println("4. Sraone");
                System.out.println("5. Chithu (Copy of Sai)");
                System.out.print("Select Account Holder: ");

                int choice = sc.nextInt();

                Employees user = null;

                switch (choice) {
                case 1:
                    user = sai;
                    break;
                case 2:
                    user = nivas;
                    break;
                case 3:
                    user = akesh;
                    break;
                case 4:
                    user = sraone;
                    break;
                case 5:
                    user = chithu;
                    break;
                default:
                    System.out.println("Invalid Account Holder Selection.");
                    continue;
                }

                System.out.println("\n----- Banking Services -----");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Account Details");
                System.out.print("Choose a service: ");

                int service = sc.nextInt();

                switch (service) {

                case 1:
                    user.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    int depositAmount = sc.nextInt();
                    user.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    int withdrawAmount = sc.nextInt();
                    user.withdraw(withdrawAmount);
                    break;
                    
                case 4:
                    user.displayDetails();
                    break;

                default:
                    System.out.println("Invalid Service Choice.");
                }

                break;
                

            case 2:
                System.out.println("\n----- HELP -----");
                System.out.println("Website: wwwkartheeklovable.com ");
                System.out.println("Helpline No : 9182490868");
                break;

            case 3:
                System.out.println("Thank you for using our services.");
                System.out.println("Good Bye!");
                sc.close();
                System.exit(0);

            default:
                System.out.println("Please choose only 1, 2, or 3.");
            }
        }
    }
}