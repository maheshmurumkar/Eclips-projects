package com.parkingsystem.validation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.parkingsystem.model.Vehicle;

public class FileOperation {
	
	public static void addVehicleDetails(Vehicle vehicle) throws IOException {
		FileWriter filewriter = new FileWriter("vehicleData.txt",true);
		BufferedWriter bufferedwriter = new BufferedWriter(filewriter);
		bufferedwriter.write(vehicle.getVehicleNumber()+" "+vehicle.getOwnerName()+" "+vehicle.getVehicleType());
		bufferedwriter.newLine();
		bufferedwriter.close();
		System.out.println("Vehicle Details added");
	}

	public static void getAllVehicleDetails()  throws IOException{
		FileReader filereader = new FileReader("vehicleData.txt");
		BufferedReader bufferedreader = new BufferedReader(filereader);
		String data;
		System.out.println("================================");
		System.out.println("========ALL VEHICLE DATA========");
		System.out.println("================================");
		while((data=bufferedreader.readLine())!=null){
			System.out.println(data);
		}
		bufferedreader.close();
	}
	
	public static void fileinformation() {
		File file = new File("vehicleData.txt");
		System.out.println("File name is        : "+file.getName());
		System.out.println("File path is        : "+file.getPath());
		System.out.println("File length is      : "+file.length());
		System.out.println("File lastmodified at: "+file.lastModified());
		System.out.println("File Totalspace is  : "+file.getTotalSpace());
		System.out.println("File Free Space is  : "+file.getFreeSpace());
	}
	
	public static void backupfile() throws IOException {
		FileInputStream fis = new FileInputStream("vehicleData.txt");
		FileOutputStream fos = new FileOutputStream("vehicleData_backup.txt");
		int data;
		while((data=fis.read())!=-1) {
			fos.write(data);
		}
		fis.close();
		fos.close();
		System.out.println("Backup file created");
	}
	
	public static void deleteFile() {
		File file = new File("vehicleData.txt");
		if(file.exists()) {
			if(file.delete()) {
				System.out.println("File Deleted.....");
			}else {
				System.out.println("File not found");}
			}
	}
}
