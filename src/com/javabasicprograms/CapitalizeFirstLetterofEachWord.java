package com.javabasicprograms;

public class CapitalizeFirstLetterofEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  String str = "java is easy";

	        String[] words = str.split(" ");

	        String result = "";

	        for (String word : words) {
	            result += Character.toUpperCase(word.charAt(0))
	                    + word.substring(1) + " ";
	        }

	        System.out.println(result.trim());

	}

}
