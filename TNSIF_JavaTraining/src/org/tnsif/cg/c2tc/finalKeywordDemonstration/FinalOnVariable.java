package org.tnsif.cg.c2tc.finalKeywordDemonstration;

public class FinalOnVariable {

	public static void main(String[] args) {
		final String Bank_name="Canara bank";
		final double Min_Balance=1000;
		final long accNumber=1001;
		
		double balance=5000;
		double withdrawAmt=2000;
		
	System.out.println("Bank:"+Bank_name);
	System.out.println("Account Number:"+accNumber);
	
	//withdraw
	if(balance-withdrawAmt>=Min_Balance) {
		balance=balance-withdrawAmt;
		System.out.println("Withdraw:"+withdrawAmt);
	}
	else {
		System.out.println("Insufficient balance");
	}
	System.out.println("Balance:"+balance);
	}

}
