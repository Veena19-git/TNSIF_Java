package org.tnsif.cg.c2tc.oops;


class ShopBill
{
	double calculateBill(double price) {
		return price;
	}
	
	
	double calculateBill(double price, int quantity) {
		return price*quantity;
	}
	
	
	double calculateBill(double price, int quantity,double discountPercent) {
		double total=price*quantity;
		return total-(total-discountPercent/100);
	}
}



public class MethodOverloadingDemo {

	public static void main(String[] args) {
		ShopBill sb=new ShopBill();
		System.out.println("Single item bill:" +sb.calculateBill(100));
		System.out.println("Bill for 3 item:" +sb.calculateBill(100,3));
		System.out.println("Discount applied:"+sb.calculateBill(100, 3, 10));
	}

}
