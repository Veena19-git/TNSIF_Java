package org.tnsif.cg.c2tc.javabasics;

//Food delivery summary system
public class DataTypeDemo {

	public static void main(String[] args) {
	
		//Primitive datatypes
	int	orderId=101;
	double price=299.99;
	boolean isDelivered=false;
	char rating='A';
	float deliverydist=5.3f;
	long deliveryBoyMobile=9876543210L;
	byte deliverTime=45;
	short restuarantID=12;
	
	
	//Non-primitive datatypes
	String CustomerName="Anu";
	String[] foodItems= {"Burger","Fries","Biriyani"};
	
	System.out.println("Order summary");
	System.out.println("Customer Name:" +CustomerName);
	System.out.println("orderID:" +orderId);
	System.out.println("RestuarantID:" +restuarantID);
	System.out.println("DeliveryBoyMobile:" +deliveryBoyMobile);
	System.out.println("FoodItems:");
	for(String item:foodItems) {
		System.out.println("-" +item);
	}
	System.out.println("Total Price:" +price);
	System.out.println("Delivery distance:" +deliverydist);
	System.out.println("Delivery time:" +deliverTime);
	System.out.println("Is delivered:" +isDelivered);
	System.out.println("Rating:" +rating);
	}

}
