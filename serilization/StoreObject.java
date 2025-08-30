package com.mustafa.Aug18.Serialization;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

import com.InputOutput.FileOutputStream;

public class StoreObject {

	public static void main(String[] args)throws IOException  {
		
		
		
	
			var fout=new java.io.FileOutputStream(new File("C:\\Users\\hp\\OneDrive\\Desktop\\File\\Test.txt"));
			var foo=new ObjectOutputStream(fout);
			var sc=new Scanner(System.in);
			try (fout;foo;sc){
				ArrayList<Student> list=new ArrayList();
				System.out.print("enter how many student entry: ");
				int num=Integer.parseInt(sc.nextLine());
				for(int i=1;i<=num;i++) {
					list.add(Student.getStudentObject());
					
					
					
				}
				foo.writeObject(list);
				System.out.println("data stored sucessfully");
				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
		

	}

}
