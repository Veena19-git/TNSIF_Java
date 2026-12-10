package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodIem {

	
	//variables
	String name;
	double price;
	String category;
	
	void displayDetails() {
		System.out.println("Food name:" +name);
		System.out.println("Price:" +price);
		System.out.println("Category:" +category);
		System.out.println("-----------------------------");
	}
	
	public static void main(String[] args) {
		ObjectDemo_FoodIem item1=new ObjectDemo_FoodIem();
		item1.name="Veg Burger";
		item1.price=129.44;
		item1.category="Fast food";
		
		ObjectDemo_FoodIem item2=new ObjectDemo_FoodIem();
		item2.name="Paneer pizza";
		item2.price=150.44;
		item2.category="Italian";
		
		ObjectDemo_FoodIem item3=new ObjectDemo_FoodIem();
		item3.name="Cold Coffee";
		item3.price=100.44;
		item3.category="Beverage";
		
		item1.displayDetails();
		item2.displayDetails();
		item3.displayDetails();
		
	}
}
