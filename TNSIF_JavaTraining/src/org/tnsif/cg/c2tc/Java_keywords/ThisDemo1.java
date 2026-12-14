package org.tnsif.cg.c2tc.Java_keywords;


class Person{
	private String name;
	private int age;
	
	//getter and setter
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	
	//getter and setter
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
	
	void displayDetails()
	{
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
	}
}



public class ThisDemo1 {

	public static void main(String[] args) {
		Person p1=new Person();
		p1.setName("Kunal");
		p1.setAge(25);
		
		Person p2=new Person();
		p2.setName("Siya");
		p2.setAge(22);
		
		System.out.println("First person details:");
		p1.displayDetails();
		
		System.out.println("--------------------------");
		
		System.out.println("Second person details:");
		p2.displayDetails();
	}

}
