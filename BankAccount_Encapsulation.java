package com.java.basics;

public class BankAccount_Encapsulation {
	private long Account;
	private double balance;
	
	BankAccount_Encapsulation(long acc,double bal){
		this.Account=acc;
		this.balance=bal;
	}
	
	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("Deposited: " + amount);
	}
	
	public void withdraw(double amount) {
		balance = balance - amount;
		if(amount <= balance) {
			System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
	}
	
	public void displayBalance() {
		 System.out.println("Account Number: " + Account);
	        System.out.println("Current Balance: " + balance);
	}

	public static void main(String[] args) {
		BankAccount_Encapsulation obj=new BankAccount_Encapsulation(786567657,24500);
		
		obj.deposit(1000);
        obj.withdraw(2000);
		obj.displayBalance();

	}

}
