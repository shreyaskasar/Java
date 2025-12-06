package com.java.practice;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in)){
			
			System.out.println("Enter Number: ");
			int number = sc.nextInt();
			
			int temp = number, sum = 0;
			
			while(temp>0) {
				
				int d = temp%10;
				sum += d * d* d;
				temp /= 10;
				
			}
			
			System.out.println(sum==number ? "Armstrong" : "Not Armstrong");
			
		}

	}

}
