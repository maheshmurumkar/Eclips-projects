package com.cms.controller;

import java.util.Scanner;

import com.cms.service.CMSService;
import com.cms.serviceImpl.CMSServiceImpl;

public class CMSAdmin {

	public static void main(String[] args) {

		System.out.println("==COURSE MANAGMENT SYSTEM===");
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		CMSService cms = new CMSServiceImpl();

		while (flag) {
			System.out.println("--------------------------");
			System.out.println("__________________________");
			System.out.println("|1 | Add Course Details   |");
			System.out.println("|2 | Show Course Details  |");
			System.out.println("|3 | Add Faculty Details  |");
			System.out.println("|4 | Show Faculty Details |");
			System.out.println("|5 | Add Batch Details    |");
			System.out.println("|6 | Show Batch Details   |");
			System.out.println("|7 | Add Student Details  |");
			System.out.println("|8 | Show Student Details |");
			System.out.println("|9 | Update Details       |");
			System.out.println("|10| Delete Details       |");
			System.out.println("|11| Exit                 |");
			System.out.println("|__|______________________|");
			System.out.println(" Please enter your choice from above ");
			
			int ch = sc.nextInt();
			
			switch(ch) {
			case 1:
				cms.addCourse();
			break;
			case 2:
				cms.displayCourse();
			break;
			case 3:
				cms.addFaculty();
			break;
			case 4:
				cms.displayFaculty();
			break;
			case 5:
				cms.addBatch();
			break;
			case 6:
				cms.displayBatch();
			break;
			case 7:
				cms.addStudent();
			break;
			case 8:
				cms.displayStudent();
			break;
			case 9:
				cms.updateDetails();
			break;
			case 10:
				cms.deleteDetails();
			break;
			case 11:
				flag=false;
			break;
			default:
				System.out.println("Entered Wrong choice, Enter bet 1 to 10");
			}
		}
		System.out.println("===THANK YOU===");
		sc.close();
	}

}
