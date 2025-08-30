package com.mustafa.Aug18.Serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class StudentDeserialization {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) throws Exception {
		var fin=new FileInputStream("C:\\Users\\hp\\OneDrive\\Desktop\\File\\Test.txt");
		var ois=new ObjectInputStream(fin);
		try(fin;ois){
			//Student st=null;
			ArrayList<Student> students = (ArrayList<Student>) ois.readObject();
		
			for(Student student:students) {
				System.out.println(student);
				
			    
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		

	}

}
