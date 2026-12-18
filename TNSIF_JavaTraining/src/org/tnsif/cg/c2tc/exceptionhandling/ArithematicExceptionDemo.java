package org.tnsif.cg.c2tc.exceptionhandling;

public class ArithematicExceptionDemo {

	public static void main(String[] args) 
	{
		int num1=50/5;
		System.out.println(num1);
		
		int num2=50/10;
		System.out.println(num2);
		
		
		//try and catch block
		try 
		{
			int num3=50/0;                          
		    System.out.println(num3);
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
		
//		int num3=50/0;                          //Arithmetic Exception
//		System.out.println(num3);
		
		
		int num4=50/25;
		System.out.println(num4);

	}

}
