package com.parkingsystem.controller;

import java.io.IOException;
import java.util.Scanner;

import com.parkingsystem.exceptionhandling.InvalidVEHOwnName;
import com.parkingsystem.exceptionhandling.InvalidVehNum;
import com.parkingsystem.exceptionhandling.InvalidVehType;
import com.parkingsystem.serviceImpl.Parkinglot;
import com.parkingsystem.validation.FileOperation;

public class InputHelper {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Parkinglot pl = new Parkinglot();
		boolean flag = true;
		while(flag) {
			System.out.println("=====Parking System======");
			System.out.println("__________________________");
			System.out.println("|1| Add Vehicle          |");
			System.out.println("|2| Display Vehicle      |");
			System.out.println("|3| Search vehicle by No.|");
			System.out.println("|4| Count Vehicle by Type|");
		    System.out.println("|5| Show All Vehicle     |");
			System.out.println("|6| Show File Info       |");
			System.out.println("|7| Create Backup        |");
			System.out.println("|9| Delete File          |");
			System.out.println("|9| Exit                 |");
		    System.out.println("|_|______________________|");
		    System.out.println(" Please Enter your Choice ");
		
		    int ch = sc.nextInt();
		    switch(ch) {
		    case 1:
		    	try {
					pl.addVehicle();
				} catch (InvalidVehNum e1) {
					System.out.println(e1.getMessage());
				} catch (InvalidVEHOwnName e) {
					System.out.println(e.getMessage());
				} catch (InvalidVehType e) {
					System.out.println(e.getMessage());
				}
		    	break;
		    case 2:
		    	pl.displayVehicle();
		    	break;
		    case 3:
		    	pl.searchVehicle();
		    	break;
		    case 4:
		    	pl.countVehicle();
		    	break;
		    case 5:
		    	try {
					FileOperation.getAllVehicleDetails();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		    	break;
		    case 6:
		    	FileOperation.fileinformation();
		    	break;
		    case 7:
		    	try {
					FileOperation.backupfile();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		    	break;
		    case 8:
		    	FileOperation.deleteFile();
		    	break;
		    case 9:
		    	flag=false;
		    	break;
		    default:
		    	System.out.println("Entered Wrong Choice");	
		    break;
		    }
		 
		}
		System.out.println("===Thank you for Visiting===");
		sc.close();
	}

}
