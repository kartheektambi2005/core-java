package com.javabasicprograms;
import java.util.Scanner;

class Employee{
	int balance=0;
	int accNumber;
	String eName;
	String address;
	static String Bank = "SBI";
	Employee(int accno,String name,String addr){
		accNumber=accno;
		eName=name;
		address=addr;
	}
	void checkBalance() {
		System.out.println("The current bank account balance : "+balance);
	}
	void deposit(int amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println(amount+"is deposited to account and balance :"+balance);
		}
		else {
		System.out.println("Kindly check the balance is negative value..")	;
		}
	}
	void withdraw(int amount) {
		if(balance>=amount) {
			balance-=amount;
			System.out.println(amount+"is withdrawn and updated balance:"+balance);
		}
		else {
			System.out.println("Insufficient funds..Can't withdraw..");
		}
	}
	void displayDetails() {
		 System.out.println("Account Number : " + accNumber);
	     System.out.println("Employee Name  : " + eName);
	     System.out.println("Address        : " + address);
	     System.out.println("Bank Name      : " + Bank);
	}
}
public class Constuctors {

	public static void main(String[] args) {
		
Employee sunitha = new Employee(101, "Sunitha", "Hyderabad");
Employee jagan = new Employee(102, "Jagan", "kurnool");
Employee teju = new Employee(103, "Teju", "kakinada");
Employee hasini = new Employee(104, "Hasini", "kokinada");
Scanner sc = new Scanner(System.in);
while(true) {
	System.out.println("=====ATM MENU=====");
	System.out.println("1.Banking.");
	System.out.println("2.Help.");
	System.out.println("3.Exit.");
	System.out.println("4.Choose any option...");
	int option=sc.nextInt();
	switch(option) {
	case 1:
		     System.out.println("==== Account Holder ====");
             System.out.println("1. Sunitha");
             System.out.println("2. Jagan");
             System.out.println("3. Teju");
             System.out.println("4. Hasini");
             int choice = sc.nextInt();
             Employee user = null;
             switch(choice) {
             case 1:
            	 user = sunitha;
            	 break;
             case 2:
            	 user = jagan;
            	 break;
             case 3:
            	 user = teju;
            	 break;
             case 4:
            	 user = hasini;
            	 break;
             default:
                 System.out.println("Invalid User Choice");
             }
             System.out.println("\n===== Banking Service =====");
             System.out.println("1. Check Balance");
             System.out.println("2. Deposit");
             System.out.println("3. Withdraw");
             System.out.println("4. Account Details");
             int service = sc.nextInt();
		switch(service) {
		case 1:
			sunitha.checkBalance();
			break;
		case 2:
			jagan.checkBalance();
			break;
		case 3:
			teju.checkBalance();
			break;
		case 4:
			hasini.checkBalance();
			break;
		default : 
			System.out.println("choose only 1,2,3 or 4");
		}
			System.out.println("Enter the amount to deposit:");
			int amount=sc.nextInt();
			switch(option) {
			case 1:
				sunitha.deposit(amount);
				break;
			case 2:
				jagan.deposit(amount);
				break;
			case 3:
				teju.deposit(amount);
				break;
			case 4:
				hasini.deposit(amount);
				break;
			}
			System.out.println("Enter the amount to withdraw");
			amount=sc.nextInt();
			switch(option) {
			case 1:
				sunitha.withdraw(amount);
				break;
			case 2:
				jagan.withdraw(amount);
				break;
			case 3:
				teju.withdraw(amount);
				break;
			case 4:
				hasini.withdraw(amount);
				break;
				}
		break;
	case 2:
		System.out.println(" www.kartheeklovable.com");
		System.out.println("9182490868 ");
		break;
	case 3:
		System.out.println("Thank you for using our services...");
		System.out.println("Bye");
		System.exit(0);
		default:
		System.out.println("Choose only 1,2 or 3:");
		sc.close();
	}

}
	}

}