package org.tnsif.cg.c2tc.wrapperclasses;

public class WrapperClass {

	public static void main(String[] args)
	{
		int quantity=2;
		
		//Auto Boxing
		Integer foodQuantity=quantity;
		
		System.out.println("Food Quantity:"+foodQuantity);
		System.out.println("Data Type:"+foodQuantity.getClass().getName());
		
		//Un Boxing
		int finalQuantity=foodQuantity;
		
		double price=150;
		double totalAmount=finalQuantity*price;
		
		System.out.println("Total amoount:"+totalAmount);

	}

}
