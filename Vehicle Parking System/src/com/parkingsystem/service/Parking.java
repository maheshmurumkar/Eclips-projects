package com.parkingsystem.service;

import com.parkingsystem.exceptionhandling.InvalidVEHOwnName;
import com.parkingsystem.exceptionhandling.InvalidVehNum;
import com.parkingsystem.exceptionhandling.InvalidVehType;

public interface Parking {
	
	void addVehicle() throws InvalidVehNum, InvalidVEHOwnName, InvalidVehType;
	void displayVehicle();
	void searchVehicle();
	void countVehicle();

}
