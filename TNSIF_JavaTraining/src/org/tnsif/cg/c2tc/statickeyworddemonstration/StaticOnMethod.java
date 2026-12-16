package org.tnsif.cg.c2tc.statickeyworddemonstration;

class Bill
{
	static double calGST(double amount, double gstPercent) {
		return amount*gstPercent/100;
	}
	static double getTotal(double amount,double gstPercent) {
		return amount+calGST(amount,gstPercent);
	}
}


public class StaticOnMethod {

	public static void main(String[] args) {
		System.out.println("Item 1 GST:" +Bill.calGST(1000, 18));
		System.out.println("Item 1 total:" +Bill.getTotal(1000, 18));
		System.out.println("-------------------------");
		System.out.println("Item 2 GST:" +Bill.calGST(500, 5));
		System.out.println("Item 2 total:" +Bill.getTotal(500, 5));
	}

}
