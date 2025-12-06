package com.java.practice;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in)){
			
			System.out.println("Enter a number: ");
			
			int number = sc.nextInt();
			
			for(int i = 1; i <= 10; i++) {
				System.out.println(number + " x " + i + " = " + number*i);
			}
			
		}
	}

}
