package com.javabasicprograms;

import java.util.Scanner;

public class Rangeprimenumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 System.out.print("Enter numer: ");
	        int n = sc.nextInt();
	        for (int num = 2;num<= n;num++) {
	            boolean Prime = true;

	            for(int i = 2;i < num;i++) {
	                if (num % i == 0) {
	                    Prime= false;
	                    break;
	                }
	            }
	           if(Prime){
	                System.out.println(num);
	            }
	        }
	        sc.close();
	    }
	}

