package org.tnsif.cg.c2tc.oops;

//super class
class BankAccount1           
{
	double balance=50000;
	
	void checkBalance()
	{
		System.out.println("Balance:" +balance);
	}
}


//child class inherits the super class
class LoanAmount extends BankAccount1
{
	double calculateInterest(double loanAmount,double rate)
	{
		return loanAmount*rate/100;
	}
}


//child class inherits its super class
class HomeLoanAmount extends LoanAmount
{
	void calculateTotal(double loanAmount,double interest)
	{
		double total=loanAmount+interest;
		
		System.out.println("Loan Amount:" +loanAmount);
		System.out.println("Interest:" +interest);
		System.out.println("Total Amount:" +total);
	}
}


public class MultiLevelInheritanceDemo {

	public static void main(String[] args) {
		HomeLoanAmount hm=new HomeLoanAmount();
		hm.checkBalance();
		double interest=hm.calculateInterest(100000, 4);
		hm.calculateTotal(100000, interest);
	}

}
