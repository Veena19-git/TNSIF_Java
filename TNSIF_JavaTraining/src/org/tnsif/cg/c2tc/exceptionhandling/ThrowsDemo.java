package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.FileNotFoundException;

public class ThrowsDemo 
{
	void print()
	{
		System.out.println("Hello world");
	}
	
	void fileReading() throws FileNotFoundException
	{
		System.out.println("File not found");
	}
	
	void division() throws ArithmeticException, ClassNotFoundException
	{
		System.out.println("Can't divide by zero");
	}

	
	
	public static void main(String[] args) 
	{
		ThrowsDemo td=new ThrowsDemo();
		td.print();
		
		try {
		td.fileReading();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		
		try {
			td.division();
		}
		catch(ArithmeticException e ) {
			System.out.println(e);
		}
		catch(ClassNotFoundException e) {
			System.out.println(e);
		}
		
	}

}
