package com.exponent.bankaplicationUsingArray.validation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.exponent.bankingaplicationUsingArray.model.Account;

public class FileOperation {
	
	public static void saveAcoountDetails(Account ac) throws IOException {
		FileWriter filewriter = new FileWriter("accountData.txt",true);
		BufferedWriter bufferedwrite = new BufferedWriter(filewriter);
		bufferedwrite.write(ac.getName()+" "+ac.getAccNo()+" "
		              +ac.getAdharCardNo()+" "+ac.getPanCardNo()+" "+
				ac.getContact()+" "+ac.getEmailId()+" "+ac.getAccBalance());
		bufferedwrite.newLine();
		bufferedwrite.close();
		System.out.println("Account Details added");
	}
	
	public static void getAllAccount() throws IOException   {
		FileReader filereader = new FileReader("accountData.txt");
		BufferedReader bufferedreader = new BufferedReader(filereader);
		String data;
		System.out.println("================================");
		System.out.println("========ALL ACCOUNT DATA========");
		System.out.println("================================");
		while((data=bufferedreader.readLine())!= null) {
			System.out.println(data);
		}
		bufferedreader.close();
	}
	
	public static void fileInformation() {
		File file=new File("accountData.txt");
		System.out.println("File name is        : "+file.getName());
		System.out.println("File path is        : "+file.getPath());
		System.out.println("File length is      : "+file.length());
		System.out.println("File lastmodified at: "+file.lastModified());
		System.out.println("File Totalspace is  : "+file.getTotalSpace());
		System.out.println("File Free Space is  : "+file.getFreeSpace());
	}

	public static void backupFile() throws IOException {
		FileInputStream fis = new FileInputStream("accountData.txt");
		FileOutputStream fos = new FileOutputStream("accountData_backup.txt");
		int data;
		while((data = fis.read()) != -1){
			fos.write(data);
		}
		fis.close();
		fos.close();
		System.out.println("Backup File created");
	}
	
	public static void deleteFile() {
		File file = new File("accountData.txt");
		if(file.exists()) {
			if(file.delete()) {
				System.out.println("File Deleted.....");
			}else {
				System.out.println("File not found");
			}
		}
		
	}
}
