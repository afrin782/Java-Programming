package com.java.basics;

public class BankAccount {
	 long accountNo;//Instance Variable
	 double balance; 
	 
BankAccount(long acc,double bal) 
{
	this.accountNo=acc;
	this.balance=bal;
}

 void display()
 {
	 System.out.println("Account No: "+accountNo);
	 System.out.println("Balance: "+balance);
	 
 }
	public static void main(String[] args) {
		BankAccount obj=new BankAccount(542151231,45000);
		BankAccount obj1=new BankAccount(984433232,93400);
		BankAccount obj2=new BankAccount(775645344,57850);
		
		obj.display();
		System.out.println();
		obj1.display();
		System.out.println();
		obj2.display();
		
	}

}
