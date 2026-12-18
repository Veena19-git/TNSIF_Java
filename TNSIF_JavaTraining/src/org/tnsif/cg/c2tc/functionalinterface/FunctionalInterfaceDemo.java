package org.tnsif.cg.c2tc.functionalinterface;

@FunctionalInterface                              //should say the compiler to treat this program as functional interface by using this annotation
interface Notification
{
	void notifyUser(String message);
}


class EmailNotification implements Notification
{
	@Override
	public void notifyUser(String message) 
	{
		System.out.println("Sending Email:"+message);
	}
}


class SmsNotification implements Notification
{
	@Override
	public void notifyUser(String message)
	{
		System.out.println("Sending SMS:"+message);
	}
}


public class FunctionalInterfaceDemo {

	public static void main(String[] args) 
	{
		Notification email=new EmailNotification();
		email.notifyUser("Meeting at 10AM");
		
		Notification sms=new SmsNotification();
		sms.notifyUser("Assignment submitted");
	}

}
