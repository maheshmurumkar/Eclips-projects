package com.exponent.bankaplicationUsingArray.validation;

import java.util.Scanner;

public class Validation {
	
	static Scanner sc = new Scanner(System.in);
			
	public static long accNum() {
		long accNum= (long)(Math.random() * Math.pow(10,12));
		return accNum;
		
	}
	
public static double accBal() {
		
		double accBal= sc.nextDouble();
		if(accBal>5000) {
			sc.nextLine();
			return accBal;
		}
		
			System.out.println("Account opening balance should be greater than 5000");
	
		return accBal();
		
	}
	
	public static long contNum() {
		
		long contNum= sc.nextLong();
		if(contNum>6000000000l && contNum<10000000000l) {
			sc.nextLine();
			return contNum;
		}
		
			System.out.println("please enter correct 10 digit Contact num");
	
		return contNum();
		
	}
	
	public static String adharNum() {
		String adNum=sc.nextLine();
		if(adNum.matches("[2-9]{1}[0-9]{3}[ ]{1}[0-9]{4}[ ]{1}[0-9]{4}")) {
			return adNum;
		}
			System.out.println("please enter correct 12 digit Adhar num with space after 4 numbers");
		
		return adharNum();
	}
	
	public static String pannum() {
		while(true) {
		String pannum=sc.nextLine();
		if(pannum.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
			return pannum;
	}
		System.out.println("Please enter correct Pan number");
	}
	}
		
		public static String email() {
			while(true) {
			String email=sc.nextLine();
			if(email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
				return email;
		}
			System.out.println("Please enter valid email ID");
		}
	
	}
	}

