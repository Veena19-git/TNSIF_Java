package org.tnsif.cg.c2tc.Java_keywords;



class Patient1{
	String PatientId="P201";
	String name="Suresh";
	
	void showBill()
	{
		System.out.println("Patient ID is:" +PatientId);
		System.out.println("Name:" +name);
	}
}

class InsuredPatient1 extends Patient1{
	
	String insuranceCompany="Star Health";
	
	void showBill()
	{
		super.showBill();
		System.out.println("Insurance Company:" +insuranceCompany);
		
	}
}
public class SuperOnMethodDemo {

	public static void main(String[] args) {
		InsuredPatient1 insp=new InsuredPatient1();
		insp.showBill();
		
	}

}
