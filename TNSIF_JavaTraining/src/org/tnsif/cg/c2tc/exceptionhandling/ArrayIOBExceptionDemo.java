package org.tnsif.cg.c2tc.exceptionhandling;

public class ArrayIOBExceptionDemo {

	public static void main(String[] args)
	{
		int a[]=new int[4];
//		int i=a[5];
//		System.out.println(i);

		
		try
		{
			int i=a[5];
			System.out.println(i);
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
