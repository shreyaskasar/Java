package com.java.practice;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter a number to get it's factorial: ");
			
			int number = sc.nextInt();
			int fact = 1;
			
			for(int i=1;i<=number;i++) {
				fact *= i; 
			}
			
			System.out.println("Factorial of " + number + " is: " + fact);
		}
	}
}
