package org.tnsif.cg.c2tc.interfacedemo;

public class InterfaceDemo {

	public static void main(String[] args)
	{
		Bank b1=new SBI();
		Bank b2=new HDFC();
		
		b1.deposit(3000);
		b1.withdraw(2000);
		System.out.println("SBI interest:" +b1.getInterestRate()+"%");
		
		System.out.println("---------------------------");
		
		b2.deposit(3000);
		b2.withdraw(2000);
		System.out.println("HDFC interest:" +b2.getInterestRate()+"%");

	}

}
