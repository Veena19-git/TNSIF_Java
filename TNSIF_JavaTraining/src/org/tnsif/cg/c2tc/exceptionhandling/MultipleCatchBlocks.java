package org.tnsif.cg.c2tc.exceptionhandling;

public class MultipleCatchBlocks {

	public static void main(String[] args) 
	{
		int num[]=new int [4];
		
		try 
		{
			num[9]=50/0;
		}
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}

	}

}
