package com.java.practice;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter string to check if it's Palindrome or not: ");
			String s = sc.next();
			s = s.toLowerCase();
			isPalindrome(s);
		}
	}
	
	public static void isPalindrome(String s) {
		
		String reverseString = "";
		
		for(int i=s.length()-1;i>=0;i--) {
			
			reverseString += s.charAt(i);
			
		}
		
		if(s.equals(reverseString)) {
			System.out.println(s + " is a Palindrome String.");
		}
		else {
			System.out.println(s + " is not a Palindrome String.");
		}
	}

}
