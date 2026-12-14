package org.tnsif.cg.c2tc.Java_keywords;

//parent class
class Patient2{
	String patientId;
	String name;
	
	Patient2(String PatientId, String name){
		this.patientId=PatientId;
		this.name=name;
		System.out.println("Patient details:");
	}
	
}

//child class
class InsuredPatient2 extends Patient2
{
	String companyName;
	InsuredPatient2(String patientId, String name, String companyName){
		super(patientId,name);
		this.companyName=companyName;
	}
	
	void showDetails() {
		System.out.println("Patient Id:"+patientId);
		System.out.println("Name:" +name);
		System.out.println("Company Name:" +companyName);
	}
}
public class SuperOnConstructor {

	public static void main(String[] args) {
		InsuredPatient2 insp= new InsuredPatient2("P200","Suresh","Star health");
		insp.showDetails();
	}

}
