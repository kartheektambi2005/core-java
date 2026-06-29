package com.javabasicprograms;

public class RemoveAllWhitespaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "kartheek earth";
        String result = str.replaceAll("\\s", "");
        System.out.println(result);

	}

}
