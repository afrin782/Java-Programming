package com.java.basics;
class Notification1{
	void notification()
	{
		System.out.println("Message sent");
	}
}
class Email1 extends Notification1 {
	void notification()
	{
		System.out.println("Email sent");
	}
}
class SMS1 extends Notification1{
	@Override
	void notification()
	{
		System.out.println("SMS sent");
	}
}
class PushNotification extends Notification1{
	@Override
	void notification()
	{
		System.out.println("Push Notification Sent");
	}
}

public class Override_Notification_Poly {

	public static void main(String[] args) {
		Notification1 n;
		
		n=new Email1();
		n.notification();
		
		n=new SMS1();
		n.notification();
		
		n=new PushNotification();
		n.notification();

	}

}