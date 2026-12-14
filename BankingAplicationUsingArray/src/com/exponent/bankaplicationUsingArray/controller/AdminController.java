package com.exponent.bankaplicationUsingArray.controller;

import java.io.IOException;
import java.util.Scanner;

import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAcOpeningBalance;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAdhar;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidContNum;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidEmail;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidPanNum;
import com.exponent.bankaplicationUsingArray.service.RBI;
import com.exponent.bankaplicationUsingArray.serviceimpl.SBIImple;
import com.exponent.bankaplicationUsingArray.validation.FileOperation;

public class AdminController {

	public static void main(String[] args) {
		
		System.out.println("==WELCOME TO STATE BANK OF INDIA==");
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		RBI rbi = new SBIImple();
		
		while(flag) {
		System.out.println("--------------------------");
		System.out.println("__________________________");
		System.out.println("|1 | Create Acoount       |");
		System.out.println("|2 | Show Acc Details     |");
		System.out.println("|3 | Show Acc Balance     |");
		System.out.println("|4 | Withdrow Money       |");
		System.out.println("|5 | Deposit Money        |");
	    System.out.println("|6 | Update Acc Details   |");
	    System.out.println("|7 | Print All Account    |");
		System.out.println("|8 | Show File Info       |");
		System.out.println("|9 | Create Backup        |");
		System.out.println("|10| Delete File          |");
	    System.out.println("|11| Exit                 |");
	    System.out.println("|__|______________________|");
	    System.out.println(" Please Enter your Choice ");
	    int ch =sc.nextInt();
	    
	    switch(ch) {
	    case 1:
	    	try {
				rbi.createAccount();
			} catch (InvalidAcOpeningBalance e1) {
				System.out.println(e1.getMessage());
			} catch (InvalidContNum e) {
				System.out.println(e.getMessage());
			} catch (InvalidAdhar e) {
				System.out.println(e.getMessage());
			} catch (InvalidPanNum e) {
				System.out.println(e.getMessage());
			} catch (InvalidEmail e) {
				System.out.println(e.getMessage());
			}
	    	break;
	    case 2:
	    	rbi.showAccountDetails();
	    	break;
	    case 3:
	    	rbi.showAcoountBalance();
	    	break;
	    case 4:
	    	rbi.withdrowMoney();
	    	break;
	    case 5:
	    	rbi.depositMoney();
	    	break;
	    case 6:
	    	try {
				rbi.updateAccountDetails();
			} catch (InvalidContNum e1) {
				System.out.println(e1.getMessage());
			} catch (InvalidEmail e) {
				System.out.println(e.getMessage());
			}
	    	break;
	    case 7:
	    	try {
				FileOperation.getAllAccount();
			} catch (IOException e) {
				e.printStackTrace();
			}
	    	break;
	    case 8:
	    	FileOperation.fileInformation();
	    	break;
	    case 9:
	    	try {
				FileOperation.backupFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
	    	break;
	    case 10:
	    	FileOperation.deleteFile();
	    	break;
	    case 11:
	    	flag=false;
	    	break;
	    default:
	    	System.out.println("Entered Wrong choice, Enter bet 1 to 7");	
	    break;
	    }
		}
	    System.out.println("Thank you for Banking with SBI");
	    sc.close();
		
		}		
		

	}


