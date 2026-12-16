package org.tnsif.cg.c2tc.statickeyworddemonstration;

//college admission
class Student{
	static String clgName="TNSIF";
	static int totalStudent=0;
	String name;
	
	Student(String name){
		this.name=name;
		totalStudent++;
	}
	
	void show() {
		System.out.println("Name: "+name+" "+"& CollegeName:" +clgName);
		
	}
}


public class StaticOnVariable {

	public static void main(String[] args) {
		Student std1=new Student("Kiara");
		Student std2=new Student("Hiya");		
		
		std1.show();
		std2.show();
		
		System.out.println("Total students:" +Student.totalStudent);
	}

}
