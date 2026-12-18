package org.tnsif.cg.c2tc.markerinterface;

public class MarkerInterfaceDemo {

	public static void main(String[] args) 
	{
		Registration s1=new Student(100,"Hiya Thakur",50000,"CSE");
		Registration s2=new Student(101,"Kabir",40000,"IS");
		
		//Object obj=new Object();
		
		if(s1 instanceof Registration)                              //if(obj instanceof Registration)   to execute the else block             
		{
			System.out.println("Student is registered");
		}
		else {
			System.out.println("Student is not registered");
		}
		
	}

}
