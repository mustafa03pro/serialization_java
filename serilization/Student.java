package com.mustafa.Aug18.Serialization;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

public class Student  implements Serializable{
	  private  Integer studentId;
	  private  String studentName;
	  private   Double studentFees;
	  private  LocalDate dateOfAdmission;
	  
	  public Student(Integer studentId, String studentName, Double studentFees, LocalDate dateOfAdmission) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentFees = studentFees;
		this.dateOfAdmission = dateOfAdmission;
		
	}

	  
	  
	  public static Student getStudentObject() {
		  Scanner sc=new Scanner(System.in);
		  System.out.print("enter the student id:");
		  int id=Integer.parseInt(sc.nextLine());
		  System.out.print("enter the student name:");
		  String name=sc.nextLine();
		  System.out.print("enter the student fees:");
		  double fee=Double.parseDouble(sc.nextLine());
		  System.out.print("enter the ");
		  
		  LocalDate date=LocalDate.now();
		  
		return new Student(id, name, fee, date);
		  
		  
	  }



	  @Override
	  public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentFees=" + studentFees
				+ ", dateOfAdmission=" + dateOfAdmission + "]";
	  }
	  

}
