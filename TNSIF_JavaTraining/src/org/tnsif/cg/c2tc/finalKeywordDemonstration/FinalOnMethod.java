package org.tnsif.cg.c2tc.finalKeywordDemonstration;

class Bank1
{
	final void showBankRules()
	{
		System.out.println("Minimum balance is 1000");
	}
	
	void interest()
	{
		System.out.println("Bank interest:4%");
	}
}



class SavingAccount extends Bank1
{
	void interest()
	{
		System.out.println("Savings interest:6%");
	}
	
//	void showBankRules()     //cannot override
//	{
//		
//	}
}


public class FinalOnMethod {

	public static void main(String[] args)
	{
		SavingAccount sv=new SavingAccount();
		sv.showBankRules();
		sv.interest();
		
		
	}

}
