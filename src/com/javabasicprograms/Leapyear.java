package com.javabasicprograms;
import java.util.Scanner;

public class Leapyear {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		System.out.println(" enter the year");
		int num = sc.nextInt();
		if(num%4==0) {
			System.out.println(num + " is a leapear");
			
		}else {
			System.out.println(num + " is not a leapear");
		}
		sc.close();
		
				

	}

}
