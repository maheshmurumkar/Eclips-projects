package com.exponent.bankaplication.validation;

import java.util.Scanner;

public class Validation {
	
	static Scanner sc = new Scanner(System.in);
			
	public static long accNum() {
		long accNum= (long)(Math.random() * Math.pow(10,12));
		return accNum;
		
	}
	
	public static long contNum() {
		
		long contNum= sc.nextLong();
		if(contNum>6000000000l && contNum<10000000000l) {
			return contNum;
		}
		else {
			System.out.println("please enter correct 10 digit Contact num");
		}
		return contNum();
		
	}
	
	public static String adharNum() {
		String adNum=sc.next();
		if(adNum.matches("[2-9]{1}[0-9]{3}[ ][0-9]{4}[ ][0-9]{4}[ ][0-9]{4}")) {
			return adNum;
		}
		else {
			System.out.println("please enter correct 12 digit Adhar num with space after 4 numbers");
		}
		return adharNum();
	}
	
	public static String pannum() {
		while(true) {
		String pannum=sc.next();
		if(pannum.matches("[A-Z]{2}[0-9]{5}[A-Z]{1}")) {
			return pannum;
	}
		System.out.println("Please enter correct Pan number");
	}
	}
		
		public static String email() {
			while(true) {
			String email=sc.next();
			if(email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
				return email;
		}
			System.out.println("Please enter valid email ID");
		}
	
	}
	}

