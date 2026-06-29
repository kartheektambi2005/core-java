package com.javabasicprograms;

import java.util.Scanner;
class BankAccount{
	int balance=0;
	void checkBalance() {
		System.out.println("your account balance :"+balance);
		
	}
void withdraw(int amount) {
	if(balance>=amount) {
		balance-=amount;
		System.out.println(amount+" is withdraw and remaing:"+balance);
	}
	
	else {
		System.out.println("insufficient fundes");
	}
}
    void deposit(int amount) {
    if(amount>0) {
    	balance+=amount;
    	System.out.println(amount+" is  deposited and updated balance:"+balance);
    }
    else {
    	System.out.println(amount+" is not allowed to deposit.");
    }
}
}

public class Banking {

	public static void main(String[] args) {
		BankAccount ba=new BankAccount();
		Scanner sc=new  Scanner(System.in);
		
		while(true) {
			System.out.println("----banking ATM menu---");
			System.out.println("1. Banking services.");
			System.out.println("2.help");
			System.out.println("3.Exit");
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			switch (choice)
			{
			case 1:
				System.out.println("----Service menu---");
				System.out.println("1. Check Balance");
				System.out.println("2.Withdraw");
				System.out.println("3.Deposite");
				System.out.println("Enter your choice:");
				int Option=sc.nextInt();
				switch (Option)
				{
				case 1:
					ba.checkBalance();
					break;
				case 2:
					System.out.println("enter amounr to withdraw.");
					int amount=sc.nextInt();
					ba.withdraw(amount);
					break;
					case 3:
					    System.out.println("Enter amount to deposit:");
					   amount=sc.nextInt();
					    ba.deposit(amount);
					    
					    break;
					
					}
			break;
			case 2:
				System.out.println("help line no 9182490868.");
				break;
			case 3:
				System.out.println("thank you for using karteek bank❤️❤️👍");
				System.exit(0);
					}
			

}
}
}