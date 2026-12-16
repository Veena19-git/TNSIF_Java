package org.tnsif.cg.c2tc.finalKeywordDemonstration;


final class AadharCard
{
	long aadharNum=1234567;
	String name="Kabir";
	String dob="16-4-2023";
	
	void display()
	{
		System.out.println("Aadhar:" +aadharNum);
		System.out.println("Name:"+name);
		System.out.println("DOB:"+dob);
	}
}


//class NewAadhar extends AadharCard                  // cannot inherit because the parent class is declared as final
//{
//	
//}

public class FinalOnClass {

	public static void main(String[] args) 
	{
		AadharCard aadhar=new AadharCard();             //can create an object but cannot inherit
		aadhar.display();
		
	}

}
