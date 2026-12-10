package org.tnsif.cg.c2tc.oops;


class Employee{
	private String name;
	private int id;
	private double salary;
	
	
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		return name;
	}
	
	
	public void setid(int id) {
		this.id=id;
	}
	
	public int getid() {
		return id;
	}
	
	
	public void setsalary(double salary) {
		this.salary=salary;
	}
	public double getsalary() {
		return salary;
	}
}
public class UsingEncapsulation {

	public static void main(String[] args) {
		
		Employee emp1=new Employee();
		emp1.setname("Pavan");
		emp1.setid(062);
		emp1.setsalary(60000);
		
		System.out.println("Employee name:" +emp1.getname());
		System.out.println("Employee ID:" +emp1.getid());
		System.out.println("Employee salary:" +emp1.getsalary());
	}

}
