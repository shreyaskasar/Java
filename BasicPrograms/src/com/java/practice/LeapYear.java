package com.java.practice;

public class LeapYear {

	public static void main(String[] args) {
		
		isLeapYear(2000);
		
		isLeapYear(2001);
		
		isLeapYear(2002);
		
		isLeapYear(2003);
		
		isLeapYear(2004);
		
	}
	
	public static void isLeapYear(int year) {
		
		boolean isLeap = false;
		
		if(year % 4 == 0) {
			isLeap = true;
			
			if(year % 100 == 0) {
				
				if(year % 400 == 0) {
					isLeap = true;
				}
				else {
					isLeap = false;
				}
			}
		}
		
		else {
			isLeap = false;
		}
		
		if(!isLeap) {
			System.out.println(year + ": Non Leap Year");
		}
		else {
			System.out.println(year + ": Leap Year");
		}
		
		
	}

}
