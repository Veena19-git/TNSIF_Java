package org.tnsif.cg.c2tc.oops;


class Employee1
{
	int empId;
	String name;
	String dept;
	double salary;
	
	//default constructor
	Employee1(){
		
	}
	
	//constructor with 2 parameters
	Employee1(int empId, String name){
		this.empId=empId;
		this.name=name;
	}
	
	//constructor with 3 parameters
	Employee1(int empId, String name,String dept){
		this.empId=empId;
		this.name=name;
		this.dept=dept;
	}
	
	//constructor with 4 parameters
	Employee1(int empId, String name,String dept,double salary){
		this.empId=empId;
		this.name=name;
		this.dept=dept;
		this.salary=salary;
	}
	
	void displayDetails()
	{
		System.out.println("Employee ID:"+empId);
		System.out.println("Employee name:"+name);
		System.out.println("Employee department:"+dept);
		System.out.println("Employee salary:"+salary);
		System.out.println("------------------------");
	}
}
	
	
public class ConstructorOverloadingDemo {

	public static void main(String[] args) {
		Employee1 emp1=new Employee1();
		
		Employee1 emp2=new Employee1(100,"Kunal");
		
		Employee1 emp3=new Employee1(101,"Siya","Software");
		
		Employee1 emp4=new Employee1(102,"Kiara","HR",100000);
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();
	}

}
