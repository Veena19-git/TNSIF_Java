package org.tnsif.cg.c2tc.Java_keywords;

class Person1{
	
}

class Employee extends Person1{
	
}

class Manager extends Employee{
	
}



public class InstanceOfDemo {

	public static void main(String[] args) {
		Person1 p=new Person1();
		Employee e=new Employee();
		Manager m=new Manager();
		System.out.println(e instanceof Employee);   //instanceOf is a keyword which is used to test whether the ref_var(object) is the instance of the specific type(class, subclass or interfaces)
		System.out.println(e instanceof Person1);    // syntax: (Object) instanceof (type)
		System.out.println(e instanceof Manager);
		System.out.println(m instanceof Manager);
		System.out.println(m instanceof Employee);
		System.out.println(m instanceof Person1);
		System.out.println(p instanceof Person1);
		System.out.println(p instanceof Employee);
		System.out.println(p instanceof Manager);
	}

}
