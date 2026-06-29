package com.javabasicprograms;
import java.util.Scanner;
public class Primenumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        boolean Prime = true;
	        if (num <= 1) {
	            Prime = false;
	        } else {
	            for (int i = 2;i < num;i++) {
	                if (num % i == 0) {
	                    Prime = false;
	                    break;
	                }
	            }
	        }
	        if (Prime) {
	            System.out.println(num + " is a Prime Number");
	        } else {
	            System.out.println(num + " is Not a Prime Number");
	        }
	        sc.close();

	}

}
