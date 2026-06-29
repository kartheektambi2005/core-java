package com.javabasicprograms;

public class CountVowelsConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "KARTHEEK TAMBI".toLowerCase();
	        int vowels = 0, consonants = 0;
	        for (char ch : str.toCharArray()) {
	            if (Character.isLetter(ch)) {
	                if ("aeiou".indexOf(ch) != -1)
	                    vowels++;
	                else
	                    consonants++;
	            }
	        }
	        System.out.println("Vowels: " + vowels);
	        System.out.println("Consonants: " + consonants);

	}

}
