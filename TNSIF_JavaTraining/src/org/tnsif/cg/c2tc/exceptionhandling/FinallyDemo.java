package org.tnsif.cg.c2tc.exceptionhandling;

public class FinallyDemo {

	public static void main(String[] args) 
	{
		try {
		int data=10/0;
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		finally
		{
			System.out.println("Finally block will get excuted regardless of exception");
			
		}

	}

}
