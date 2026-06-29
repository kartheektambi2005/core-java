package com.javabasicprograms;

public class SortedArrayCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] arr = {10, 20, 30, 40, 50};
	        boolean sorted = true;
	        for (int i = 0; i < arr.length - 1; i++) {

	            if (arr[i] > arr[i + 1]) {
	                sorted = false;
	                break;
	            }
	        }
	        if (sorted) {
	            System.out.println("Array is Sorted");
	        } else {
	            System.out.println("Array is Not Sorted");
	        }

	}

}
