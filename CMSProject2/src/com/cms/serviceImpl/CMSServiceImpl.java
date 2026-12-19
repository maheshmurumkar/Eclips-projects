package com.cms.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cms.model.Batch;
import com.cms.model.Course;
import com.cms.model.Faculty;
import com.cms.model.Student;
import com.cms.service.CMSService;

public class CMSServiceImpl implements CMSService {
	
	List<Course> course = new ArrayList<Course>();
	List<Faculty> faculty = new ArrayList<Faculty>();
	List<Batch> batch = new ArrayList<Batch>();
	List<Student> student = new ArrayList<Student>();
	
	Scanner sc = new Scanner(System.in);
	
	@Override
	public void addCourse() {
		Course c = new Course();
		System.out.println("Enter Course ID : ");
		int cid = sc.nextInt();
		c.setCid(cid);
		System.out.println("Enter Course Name : ");
		String cname= sc.next();
		c.setCname(cname);
		course.add(c);
		System.out.println("Course Added Succesfully...");
	}

	@Override
	public void displayCourse() {
		for(Course c:course) {
			System.out.println(c);
		}
	}

	@Override
	public void addFaculty() {
		Faculty f = new Faculty();
		System.out.println("Enter Faculty ID : ");
		int fid=sc.nextInt();
		f.setFid(fid);
		System.out.println("Enter Faculty Name : ");
		String fname=sc.next();
		f.setFname(fname);
		boolean found=false;
		while(true) {
		System.out.println("Enter Course Id to Assign for this faculty : ");
		int cid= sc.nextInt();
		for(Course c:course) {
			if(c.getCid()==cid) {
				f.setCourse(c);
				found=true;
				break;
			}
		}if(found) {
			break;
			}else {System.out.println("Invalid couse ID enter correct course id");}
		}
		faculty.add(f);
		System.out.println("Faculty added successfully");
	}

	@Override
	public void displayFaculty() {
		for(Faculty f:faculty) {
			System.out.println(f);
		}
		
	}

	@Override
	public void addBatch() {
		Batch b = new Batch();
		System.out.println("Enter Batch ID : ");
		int bid=sc.nextInt();
		b.setBid(bid);
		System.out.println("Enter Batch Name : ");
		String bname=sc.next();
		b.setBname(bname);
		boolean found=false;
		while(true) {
		System.out.println("Enter Faculty ID  to Assign for this Batch: ");
		int fid=sc.nextInt();
		for(Faculty f: faculty) {
			if(f.getFid()==fid) {
				b.setFaculty(f);
				found=true;
				break;
			}
		}if(found) {
			break;
			}else {System.out.println("Invalid Faculty ID enter correct Faculty ID");}
		  }
		batch.add(b);
		System.out.println("Batch added successfully");
	}

	@Override
	public void displayBatch() {
		for(Batch b:batch) {
			System.out.println(b);
		}
		
	}

	@Override
	public void addStudent() {
		Student s = new Student();
		System.out.println("Enter Student ID : ");
		int sid=sc.nextInt();
		s.setSid(sid);
		System.out.println("Enter Student Name");
		String sname=sc.next();
		s.setSname(sname);
		boolean found=false;
		while(true) {
		System.out.println("Enter Batch ID  to Assign for this Student: ");
		int bid=sc.nextInt();
		for(Batch b:batch) {
			if(b.getBid()==bid) {
				s.setBatch(b);
				found=true;
				break;
			}
		}if(found) {
			break;
			}else {System.out.println("Invalid Batch ID enter correct Batch id");}
		}
		student.add(s);
		System.out.println("Student added successfully");
	}

	@Override
	public void displayStudent() {
		for(Student s:student) {
			System.out.println(s);
		}
		
	}

	@Override
	public void updateDetails() {
		boolean flag = true;
		while (flag) {
		System.out.println("Choose which field you want to Update");
		System.out.println("__________________________");
		System.out.println("|1| Student's Batch      |");
		System.out.println("|2| Batch's Faculty      |");
		System.out.println("|3| Faculty's Course     |");
		System.out.println("|4| Exit                 |");
		System.out.println("|_|______________________|");
	    System.out.println(" Please Enter your Choice ");
		
	    int ch = sc.nextInt();
	    
	    switch(ch) {
	    case 1:
	    	Student s1=null;
	    	boolean found=false;
	    	while(true) {
	    	System.out.println("Enter Student ID whose Batch you wants to change: ");
	    	int sid=sc.nextInt();
	    	for(Student s:student) {
				if(s.getSid()==sid){
					s1=s;
					System.out.println("The Student whose Batch you want to change is:"+s.getSname());
					found=true;
					break;
				}
			}if(found) {
				break;
				}else {System.out.println("Invalid Student ID enter correct Student ID ");}
			}
	    	System.out.println("Here are Available Batches:");
	    	for(Batch b:batch) {
	    		System.out.println(b);
	    	}
	        found=false;
	    	while(true) {
	    	System.out.println("Enter Batch id from Abpove you want to assign: ");
	    	int bid=sc.nextInt();
	    	for(Batch b:batch) {
	    		if(b.getBid()==bid) {
					s1.setBatch(b);
					found=true;
					break;
				}
			}if(found) {
				break;
				}else {System.out.println("Invalid Batch ID enter correct Batch ID");}
	    	}break;
	    	
	    case 2 :
	    	Batch b1=null;
	        found=false;
	    	while(true) {
	    	System.out.println("Enter Batch ID whose Faculty you wants to change: ");
	    	int batchid=sc.nextInt();
	    	for(Batch b:batch) {
	    		if(b.getBid()==batchid) {
	    			b1=b;
	    			System.out.println("The batch whose faculty you want to change is:"+b.getBname());
	    			found=true;
					break;
				}
			}if(found) {
				break;
				}else {System.out.println("Invalid Batch ID enter correct Batch ID");}
	    	}
	    	System.out.println("Here are Available Faculties:");
	    	for(Faculty f: faculty) {
	    		System.out.println(f);
	    	}
	    	found=false;
	    	while(true) {
	    	System.out.println("Enter Faculty id from Above you want to assign: ");
	    	int fid=sc.nextInt();
	    	for(Faculty f: faculty) {
				if(f.getFid()==fid) {
					b1.setFaculty(f);
					found=true;
					break;
				}
			}if(found) {
				break;
				}else {System.out.println("Invalid Faculty ID enter correct Faculty ID");}
			}break;
	    	
	    case 3:
	    	Faculty f1=null;
	    	found=false;
	    	while(true) {
	    	System.out.println("Enter Faculty ID whose Course you wants to change: ");
	    	int facultyid=sc.nextInt();
	    	for(Faculty f:faculty) {
	    		if(f.getFid()==facultyid) {
	    			f1=f;
	    			System.out.println("The Faculty Whose course you want to change is: "+f.getFname());
	    			found=true;
					break;
				}
			}if(found) {
				break;
				}else {System.out.println("Invalid Faculty ID enter correct Faculty ID");}
	    	}
	    	System.out.println("Here are Available Courses:");
	    	for(Course c:course) {
	    		System.out.println(c);
	    	}
	    	found=false;
	    	while(true) {
	    	System.out.println("Enter Course id from Above you want to assign: ");
	    	int cid= sc.nextInt();
			for(Course c:course) {
				if(c.getCid()==cid) {
					f1.setCourse(c);
					found=true;
					break;
				}
			}if(found) {
				break;
				}else {System.out.println("Invalid couse ID enter correct Course ID");}
			}break;
	    case 4:
			flag=false;
		break;
		default:
			System.out.println("Entered Wrong choice, Enter bet 1 to 4");
		}
	    }
	  
	
	    
		
	}

	@Override
	public void deleteDetails() {
		// TODO Auto-generated method stub
		
	}



}
