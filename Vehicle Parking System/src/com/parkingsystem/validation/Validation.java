package com.parkingsystem.validation;

import java.util.Scanner;

import com.parkingsystem.exceptionhandling.InvalidVEHOwnName;
import com.parkingsystem.exceptionhandling.InvalidVehNum;
import com.parkingsystem.exceptionhandling.InvalidVehType;

public class Validation {
	
	static Scanner sc = new Scanner(System.in);
	
	public static String vnumvalidator() throws InvalidVehNum{
		while(true) {
			
		String Vnum = sc.next();
		//String str = "[A-Z]{2} [0-9]{2} [A-Z]{2} [0-9]{4}";
		//if (Vnum.matches(str)) {
		if (Vnum.matches("[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}")) {
			return Vnum;
		}else {
		throw new InvalidVehNum("Invalid vehicle number");
		}
		}
	}
	
	public static String vnamevalidator() throws InvalidVEHOwnName{
		while(true) {
		String Vname = sc.next();
		sc.nextLine();
		if (Vname.matches("^[A-Za-z ]+$")) {
			return Vname;
		}else {
		throw new InvalidVEHOwnName("plese enter valid name");
		}
		}
	}
	
	public static String vtypevalidator() throws InvalidVehType{
		while(true) {
		String Vtype = sc.next();
		if (Vtype.matches("[A-Za-z]+")) {
			return Vtype;
		}else {
			throw new InvalidVehType("Invalid vehicle Type");
		}
		
	}
	}
	
	
}
