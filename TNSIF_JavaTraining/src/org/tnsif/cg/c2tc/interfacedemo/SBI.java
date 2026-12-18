package org.tnsif.cg.c2tc.interfacedemo;

public class SBI implements Bank
{
	double balance=5000;

	@Override
	public void deposit(double amount)
	{
		balance=balance+amount;
		System.out.println("SBI:Deposit "+ amount +" & Balance:"+balance);
	}

	@Override
	public void withdraw(double amount) 
	{
		balance=balance-amount;
		System.out.println("SBI:Withdraw "+ amount +" & Balance: "+balance);
	}

	@Override
	public double getInterestRate()
	{
		return 4.0;
	}
}
