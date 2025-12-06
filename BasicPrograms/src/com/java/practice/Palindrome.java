package com.java.practice;

public class Palindrome {

	public static void main(String[] args) {
		
		int number = 123454321;
		
		int reverseNumber = reverseNumber(number);
		
		if(number == reverseNumber) {
			System.out.println(number + " is a Palindrome Number.");
		}
		else {
			System.out.println(number + " is not a Palindrome Number.");
		}

	}
	
	public static int reverseNumber(int number) {
		
		int reverseNumber = 0;
		
		while(number > 0) {
			reverseNumber = reverseNumber*10 + number%10;
			number = number/10;
		}
		
		return reverseNumber;
	}

}
