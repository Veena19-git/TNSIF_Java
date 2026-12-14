package org.tnsif.cg.c2tc.Java_keywords;


class PaymentMethod
{
	void makePayment() {
		System.out.println("Processing payment");
	}
}


class CreditCard extends PaymentMethod
{
	void swipeCard() {
		System.out.println("Swiping the card");
	}
}


class Paypal extends PaymentMethod
{
	void loginTopaypal() {
		System.out.println("Logging into Paypal");
	}
}


public class InstanceOfDemo2 {

	public static void main(String[] args) {
		PaymentMethod pm=new PaymentMethod();
		
		pm=new CreditCard();
		//pm=new Paypal();
		
		if(pm instanceof CreditCard) {
			CreditCard cc=(CreditCard)pm;
			cc.swipeCard();
		}
		else if(pm instanceof Paypal){
			Paypal pp=(Paypal)pm;
			pp.loginTopaypal();
			
		}
	}

}
