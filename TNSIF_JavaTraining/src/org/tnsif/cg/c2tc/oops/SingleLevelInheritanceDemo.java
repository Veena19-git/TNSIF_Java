package org.tnsif.cg.c2tc.oops;


//Parent class
class BankAccount                      
{
	double balance=10000;
	
	void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount deposited");
			System.out.println("Balance:" +balance);
		}
		else {
			System.out.println("Invalid deposit amount");
		}
	}
	
	void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Amount withdraw:" +amount);
			System.out.println("Balance after withdraw:" +balance);
		}
		else {
			System.out.println("Low balance");
		}
	}
}


//child class
class SavingsAccount extends BankAccount                 
{
	void CalculateInterest()
	{
		double rate=5.0;
		double interest=balance*rate/100;
		balance=balance+interest;
		
		System.out.println("Interest:" +interest);
		System.out.println("Total balance:" +balance);
	}
}
public class SingleLevelInheritanceDemo {

	public static void main(String[] args) {
		SavingsAccount sv=new SavingsAccount();
		sv.deposit(2000);
		System.out.println("------------------------");
		sv.withdraw(2000);
		System.out.println("------------------------");
		sv.CalculateInterest();
		
	}

}
