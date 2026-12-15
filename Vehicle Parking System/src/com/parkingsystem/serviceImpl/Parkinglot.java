package com.parkingsystem.serviceImpl;

import java.io.IOException;
import java.util.Scanner;

import com.parkingsystem.exceptionhandling.InvalidVEHOwnName;
import com.parkingsystem.exceptionhandling.InvalidVehNum;
import com.parkingsystem.exceptionhandling.InvalidVehType;
import com.parkingsystem.model.Vehicle;
import com.parkingsystem.service.Parking;
import com.parkingsystem.validation.FileOperation;
import com.parkingsystem.validation.Validation;

public class Parkinglot implements Parking {
	Scanner sc = new Scanner(System.in);
	private Vehicle[] arrayOfVehicle = new Vehicle[5];
	private int count = 0;
	
	private boolean vehicleadded = false;
	@Override
	public void addVehicle(){
		if(count==5) {
			System.out.println("parking is full can't add more");
			return;
		}
			Vehicle vehicle = new Vehicle();
		while(true) {
		System.out.println("Enter Vehicle Number: ");
		try {
			vehicle.setVehicleNumber(Validation.vnumvalidator());
			break;
		} catch (InvalidVehNum e) {
			System.out.println(e.getMessage());
		}
			}
		while(true) {
		System.out.println("Enter Owner Name: ");
		try {
			vehicle.setOwnerName(Validation.vnamevalidator());
			break;
		} catch (InvalidVEHOwnName e) {
			System.out.println(e.getMessage());
		}
		}
		while(true) {
		System.out.println("Enter Vehicle Type: ");
		try {
			vehicle.setVehicleType(Validation.vtypevalidator());
			break;
		} catch (InvalidVehType e) {
			System.out.println(e.getMessage());
		}
		}
		arrayOfVehicle[count]=vehicle;
		count++;
		System.out.println("Vehicle added Successfully");
		vehicleadded=true;
		try {
			FileOperation.addVehicleDetails(vehicle);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void displayVehicle() {
		if(vehicleadded) {
		System.out.println("The vehicles added to the Systems are: \n");
		 for(Vehicle v: arrayOfVehicle) {
			 if(v != null) {
			 System.out.println(v);}
		 }
		}else {System.out.println("Parking lot is Empty");}
	}

	@Override
	public void searchVehicle() {
		if(vehicleadded) {
	System.out.println("Enter your Vehicle Number: ");
	String num = sc.next();
	for (Vehicle vehicle : arrayOfVehicle) {
	if(vehicle != null && vehicle.getVehicleNumber().equals(num)) {
		System.out.println(vehicle);	}	
	}}else {System.out.println("Parking lot is Empty");}
	}

	@Override
	public void countVehicle() {
		if(vehicleadded) {
		System.out.println("Enter which type of vehicle you want to count: ");
		String type = sc.next();
		int vehicletype=0;
		for (Vehicle vehicle : arrayOfVehicle) {
		if(vehicle != null && vehicle.getVehicleType().equalsIgnoreCase(type))
		{
		 vehicletype++;	}
		}
		System.out.println("The count of vehicle type "+type+" is: "+vehicletype);
		}else {System.out.println("Parking lot is Empty");}
		}
		
	}



