package com.java.practice;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter Number: ");
			int number = sc.nextInt();
			int sum = 0;
			while(number>0) {
				sum += number % 10;
				number /= 10;
			}	
			System.out.println("Sum of digits: " + sum);
		}
	}
}
