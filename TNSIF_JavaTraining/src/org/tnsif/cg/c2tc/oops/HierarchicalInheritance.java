package org.tnsif.cg.c2tc.oops;

//parent class
class BankAccount2
{
	double balance=20000;
	
	void deposit(double amount)
	{
		if(amount>0) {
			balance=balance=balance+amount;
			System.out.println("Balance:" +balance);
		}
		else {
			System.out.println("Invalid amount");
		}
	}
}


//child class
class SavingsAccount1 extends BankAccount2
{
	void calculateInterest()
	{
		double interest=balance*5/100;
	}
}


//child class
class CurrentAccount extends BankAccount2
{
	void withdraw(double amount)
	{
		double overdraftLimit=10000;
		
		if(amount<=balance+overdraftLimit)
		{
			balance=balance-amount;
			System.out.println("Withdraw sucessful");
			System.out.println("Balance:" +balance);
		}
		else {
			System.out.println("Oveerdraft limit exceeded");
		}
	}
}


public class HierarchicalInheritance {

	public static void main(String[] args) {
		CurrentAccount ca=new CurrentAccount();
		SavingsAccount1 sa=new SavingsAccount1();
		sa.deposit(2000);
		sa.calculateInterest();
		
		ca.deposit(1000);
		ca.withdraw(1000);
	}
}
