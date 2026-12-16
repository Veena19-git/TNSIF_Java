package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;
public class AdvanceScannerMethod {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter some data(you can numbers or text)");
		
		while(sc.hasNext())
		{
			if(sc.hasNextInt())
				
			{
				 int intValue=sc.nextInt();
				 System.out.println("Read integer : " + intValue);
				 sc.nextLine();
			}
	   else if(sc.hasNextDouble())
			{
				double doubleValue =sc.nextDouble();
				System.out.println("Read a double "+ doubleValue);
				sc.nextLine();
			}
			else
			{
				String stringvalue =sc.next();
				System.out.println("Unkown input");
			}
		}
       sc.close();
	}

}