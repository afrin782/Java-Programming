package com.java.basics;
abstract class Payment {
double amount;
String transactionId;
String paymentDate;

    Payment(double amount, String transactionId, String paymentDate) {
        this.amount = amount;
        this.transactionId = transactionId;
        this.paymentDate = paymentDate;
    }

    void displayDetails() {
        System.out.println("Amount: " + amount);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Date: " + paymentDate);
    }

    abstract void processPayment();
}

class CreditCard extends Payment{
	CreditCard(double amount, String transactionId, String paymentDate) {
        super(amount,transactionId,paymentDate);
    }
	
	void processPayment() {
		System.out.println("Payment processed using Credit Card");
	}
}

class Upi extends Payment{
	Upi(double amount, String transactionId, String paymentDate) {
        super(amount,transactionId,paymentDate);
    }
	
	void processPayment() {
		System.out.println("Payment processed using UPI");
	}
}

class NetBanking extends Payment{
	NetBanking(double amount, String transactionId, String paymentDate) {
        super(amount,transactionId,paymentDate);
    }
	
	void processPayment() {
		System.out.println("Payment processed using Net Banking");
	}
}

public class PaymentSystem_AbstractClass {

	public static void main(String[] args) {
		 Payment p1 = new CreditCard(5000, "TXN101", "01-08-2026");
	        p1.displayDetails();
	        p1.processPayment();

	        System.out.println();

	        Payment p2 = new Upi(2500, "TXN102", "01-08-2026");
	        p2.displayDetails();
	        p2.processPayment();

	        System.out.println();

	        Payment p3 = new NetBanking(10000, "TXN103", "01-08-2026");
	        p3.displayDetails();
	        p3.processPayment();

	}

}
