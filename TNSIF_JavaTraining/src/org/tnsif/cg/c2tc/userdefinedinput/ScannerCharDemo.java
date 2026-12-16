package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		char msg=sc.next().charAt(2);
		System.out.println("The fourth character of the string is:" +msg);
		sc.close();
	}



}
