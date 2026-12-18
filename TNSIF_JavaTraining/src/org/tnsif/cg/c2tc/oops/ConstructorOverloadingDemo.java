package org.tnsif.cg.c2tc.oops;


class Employee10
{
	int empId;
	String name;
	String dept;
	double salary;
	
	//default constructor
	Employee10(){
		
	}
	
	//constructor with 2 parameters
	Employee10(int empId, String name){
		this.empId=empId;
		this.name=name;
	}
	
	//constructor with 3 parameters
	Employee10(int empId, String name,String dept){
		this.empId=empId;
		this.name=name;
		this.dept=dept;
	}
	
	//constructor with 4 parameters
	Employee10(int empId, String name,String dept,double salary){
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
		Employee10 emp1=new Employee10();
		
		Employee10 emp2=new Employee10(100,"Kunal");
		
		Employee10 emp3=new Employee10(101,"Siya","Software");
		
		Employee10 emp4=new Employee10(102,"Kiara","HR",100000);
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();
	}

}
