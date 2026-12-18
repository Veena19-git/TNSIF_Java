package org.tnsif.cg.c2tc.exceptionhandling;

public class TypesOfErrorsDemo {

	public static void main(String[] args) 
	{
		int num1=12;
		int num2=2;
		int sum=add(num1,num2);
		
		System.out.println("Sum:"+sum);
	}
	
	
	public static int add(int num1,int num2)
	{
		return num1-num2;       // Logical error occurs when the program is executed but does not produce the expected output (here instead of'+' i have done '-')
	}

}
