package com.java.practice;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in)){
			
			System.out.println("Enter Number: ");
			int number = sc.nextInt();
			int count = 0;
			
			while(number > 0) {
				
				number /= 10;
				count++;
				
			}
			
			System.out.println("Digit's count: " + count);
			
		}

	}

}
