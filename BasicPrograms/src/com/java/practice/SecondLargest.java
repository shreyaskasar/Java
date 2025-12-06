package com.java.practice;

public class SecondLargest {

	public static void main(String[] args) {
		
		int[] arr = {40,30,60,80,55,90,120,70};
		
		int largest = arr[0];
		int secondLargest = arr[0];
		
		for(int i=0; i<arr.length;i++) {
			
			if(arr[i]>largest) {
				largest = arr[i];
			}
		}
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] > secondLargest && arr[i] < largest) {
				secondLargest = arr[i];
			}
		}
		
		System.out.println("Second largest element in an array is: " + secondLargest);

	}

}
