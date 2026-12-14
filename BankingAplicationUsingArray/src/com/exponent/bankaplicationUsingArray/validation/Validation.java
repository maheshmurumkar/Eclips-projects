package com.exponent.bankaplicationUsingArray.validation;

import java.util.Scanner;

import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAcOpeningBalance;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAdhar;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidContNum;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidEmail;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidPanNum;

public class Validation {
	
	static Scanner sc = new Scanner(System.in);
			
	public static long accNum() {
		long accNum= (long)(Math.random() * Math.pow(10,12));
		return accNum;
		
	}
	
	public static double accBal() throws InvalidAcOpeningBalance {
		
		double accBal= sc.nextDouble();
		if(accBal>5000) {
			sc.nextLine();
			return accBal;
		}
		else {		
		      throw new InvalidAcOpeningBalance("Account opening balance should be greater than 5000");		   
		}	
	}
	
	public static long contNum() throws InvalidContNum {
		
		long contNum= sc.nextLong();
		if(contNum>6000000000l && contNum<10000000000l) {
			sc.nextLine();
			return contNum;
		}else {
			throw new InvalidContNum("please enter correct 10 digit Contact num");
		}
	}
	
	public static String adharNum() throws InvalidAdhar {
		String adNum=sc.nextLine();
		if(adNum.matches("[2-9]{1}[0-9]{3}[ ]{1}[0-9]{4}[ ]{1}[0-9]{4}")) {
			return adNum;
		}else {
			throw new InvalidAdhar("please enter correct 12 digit Adhar num with space after 4 numbers");
		}
	}
	
	public static String pannum() throws InvalidPanNum {
		while(true) {
		String pannum=sc.nextLine();
		if(pannum.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")) {
			return pannum;
	}else {
		throw new InvalidPanNum("Please enter correct Pan number");
	}
		}
	}
		
		public static String email() throws InvalidEmail {
			while(true) {
			String email=sc.nextLine();
			if(email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
				return email;
		}else {
			throw new InvalidEmail("Please enter valid email ID");
		}
			}
	}
	}

