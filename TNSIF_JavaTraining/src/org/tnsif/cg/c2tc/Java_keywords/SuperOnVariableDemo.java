package org.tnsif.cg.c2tc.Java_keywords;


class Patient
{
	double consulationFee=500;
}

class InsuredPatient extends Patient
{
	double consultationFee=100;
	
	void showFee() {
		System.out.println("Fee with insurance:" +consultationFee);
		System.out.println("Noramal fee:" +super.consulationFee);
	}
}


public class SuperOnVariableDemo {

	public static void main(String[] args) {
		InsuredPatient ip=new InsuredPatient();
		ip.showFee(); 
	}

}
