package org.tnsif.cg.c2tc.oops;


//parent class
class Bank
{
	void getLoanInterestRate() {
		System.out.println("General bank interest rate");
	}
}


//child class
class SBI1 extends Bank
{
	void getLoanInterestRate() {
		System.out.println("SBI interest rate:7%");
	}
}	


//child class
class HDFC extends Bank
{
		void getLoanInterestRate() {
			System.out.println("HDFC interest rate:7.6%");
	}
}
	
	
	
public class MethodOverridingDemo {

	public static void main(String[] args) {
		SBI1 sbi=new SBI1();
		HDFC hd=new HDFC();
		sbi.getLoanInterestRate();
		hd.getLoanInterestRate();
	}
}

