package com.java.practice;

import java.util.Scanner;

public class PrimeNumber {

    public static void main(String[] args) {
        
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter number: ");
            
            int number = sc.nextInt();
            
            boolean isPrime = true;
            
            for(int i=2; i<=number/2;i++) {
            	
            	if(number % 2 == 0) {
            		isPrime = false;
            	}
            }
            
            if(!isPrime) {
            	System.out.println(number + " is not a Prime Number.");
            }
            else {
            	System.out.println(number + " is a Prime Number.");
            }
        }
    }
}
