package com.java.practice;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter Number: ");
			int number = sc.nextInt();
			printFibonacci(number);
		}

	}
	
	public static void printFibonacci(int number) {
		int n1 = 0, n2 = 1;
		
		for(int i=0;i<=number;i++) {
			
			System.out.print(n1 + " ");
			
			int n3 = n1+n2;
			n1=n2;
			n2=n3;
		}
	}

}
