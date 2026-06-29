package com.javabasicprograms;

import java.util.Scanner;

public class Positivenegitivezero {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
				System.out.println("enter the number");
				int num = sc.nextInt();
				if(num>=0){
					System.out.println("positiv number");
				}else if(num<=0){
					System.out.println("nehitiv number");
					}else{
						System.out.println("it is a 0");
					}
				sc.close();
				
		
				

	}

}
