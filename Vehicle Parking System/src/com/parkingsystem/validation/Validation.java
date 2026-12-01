package com.parkingsystem.validation;

import java.util.Scanner;

public class Validation {
	
	static Scanner sc = new Scanner(System.in);
	
	public static String vnumvalidator(){
		while(true) {
		String Vnum = sc.next();
		//String str = "[A-Z]{2} [0-9]{2} [A-Z]{2} [0-9]{4}";
		//if (Vnum.matches(str)) {
		if (Vnum.matches("[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}")) {
			return Vnum;
		}
		System.out.println("Invalid vehicle number");
	}
	}
	
	public static String vnamevalidator(){
		while(true) {
		String Vname = sc.next();
		sc.nextLine();
		if (Vname.matches("^[A-Za-z ]+$")) {
			return Vname;
		}
		System.out.println("Invalid vehicle Owner name");
	}
	}
	
	public static String vtypevalidator(){
		while(true) {
		String Vtype = sc.next();
		if (Vtype.matches("[A-Za-z]+")) {
			return Vtype;
		}
		System.out.println("Invalid vehicle Type");
	}
	}
	
	
}
