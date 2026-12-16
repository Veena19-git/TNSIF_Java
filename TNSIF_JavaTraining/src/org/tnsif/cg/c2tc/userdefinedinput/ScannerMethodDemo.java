package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class ScannerMethodDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your name:");
		String name=sc.nextLine();
		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		
		System.out.println("Enter your height:");
		float ht=sc.nextFloat();
		
		System.out.println("Are you student?");
		boolean stu=sc.nextBoolean();
		
		System.out.println("Enter the aadhar card number:");
		long aadhar=sc.nextLong();
		sc.nextLine();
		
		System.out.println("Enter your favorite teacher:");
		String favtr=sc.nextLine();
		
		System.out.println("Enter your hobbies:");
		String hobby=sc.nextLine();
		
		System.out.println("Enter your daily reading time in minutes:");
		byte min=sc.nextByte();
		
		System.out.println("Enter your CGPA:");
		double cgpa=sc.nextDouble();
		
		System.out.println("Enter the number of siblings:");
		short sib=sc.nextShort();
		
		System.out.println("----------------------------------------");
		
		System.out.println("Strudent Information:");
		System.out.println("Student name:"+name);
		System.out.println("Student age:"+age);	
		System.out.println("Student height:"+ht);
		System.out.println("Are you a student:"+stu);
		System.out.println("Aadhar Card Number:"+aadhar);
		System.out.println("Favorite teacher:"+favtr);
		System.out.println("Hobbies:"+hobby);
		System.out.println("Study time:"+min);
		System.out.println("CGPA:"+cgpa);
		System.out.println("Siblings"+sib);


		
				
	}

}
