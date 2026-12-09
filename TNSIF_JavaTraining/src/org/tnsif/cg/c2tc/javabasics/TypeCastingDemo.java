package org.tnsif.cg.c2tc.javabasics;

public class TypeCastingDemo {

	public static void main(String[] args) {
		
		// Implicit casting
		//shopping cart
		
	int quantity=3;
	double pricePerItem=99.50;
	double totalPrice=quantity*pricePerItem; //int->double
	
	//Explicit casting
	double discount=10.75;
	int roundedDiscount=(int)discount; //explicit double->int
	
	double finalAmount=totalPrice-roundedDiscount;
	
	System.out.println("Online shopping summary");
	System.out.println("Items bought:" +quantity);
	System.out.println("Price per item:" +pricePerItem);
	System.out.println("Toatl price:" +totalPrice);
	System.out.println("Discount:" +discount);
	System.out.println("Rounded discount:" +roundedDiscount);
	System.out.println("Final amount:" +finalAmount);
	}
}
