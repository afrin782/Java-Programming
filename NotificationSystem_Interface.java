package com.java.basics;
interface Notification {
    void sendNotification();
}

class Email implements Notification {
    public void sendNotification() {
        System.out.println("Notification sent through Email");
    }
}

class SMS implements Notification {
    public void sendNotification() {
        System.out.println("Notification sent through SMS");
    }
}

class WhatsApp implements Notification {
    public void sendNotification() {
        System.out.println("Notification sent through WhatsApp");
    }
}

        
public class NotificationSystem_Interface {

	public static void main(String[] args) {
		Notification n1 = new Email();
        n1.sendNotification();

        Notification n2 = new SMS();
        n2.sendNotification();

        Notification n3 = new WhatsApp();
        n3.sendNotification();
    }
}