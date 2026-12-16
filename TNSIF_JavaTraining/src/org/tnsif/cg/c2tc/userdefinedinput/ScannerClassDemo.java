package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerClassDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your name:");
		String name=sc.nextLine();
		System.out.println(name);
		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		System.out.println(age);
		
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		sc.close();
	}

}
