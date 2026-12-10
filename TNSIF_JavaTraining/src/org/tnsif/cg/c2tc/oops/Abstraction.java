package org.tnsif.cg.c2tc.oops;


abstract class ATM{
	void welcomeMessage()   //concrete method (with implementation/body)
	{
		System.out.println("Welcom to ATM");
	}
	
	abstract void insertCard();    //abstract method (without implementation/body)
	abstract void enterPin();
	abstract void withdraw();
	abstract void checkBalance();
	
}

class SBI extends ATM{

	@Override
	void insertCard() {
		System.out.println("Card inserted successfully");
		
	}

	@Override
	void enterPin() {
		System.out.println("Pin entered successfully");
		
	}

	@Override
	void withdraw() {
		System.out.println("Enter the amount to withdraw:");
		System.out.println("Please collect the cash");
	}

	@Override
	void checkBalance() {
		System.out.println("Your balanace is displayed");
	}
	
}
public class Abstraction {
public static void main(String[] args) {
	SBI sbi=new SBI();
	sbi.welcomeMessage();
	sbi.insertCard();
	sbi.enterPin();
	sbi.withdraw();
	sbi.checkBalance();
	
}
}
