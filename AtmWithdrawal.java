package com.java.basics;

import java.util.Scanner;

public class AtmWithdrawal {

	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the pin:");
			int pin=sc.nextInt();
			System.out.println("Enter the balance:");
			int balance=sc.nextInt();
			System.out.println("Enter the amount:");
			int amount=sc.nextInt();
			
			if(pin==1234)//pin
			{
				if(amount<=balance)
				{
					System.out.println("Transaction Successfull!");
				}
				
				else {
					System.out.println("Insufficient Balance");
				}
			}
			else 
			{
				System.out.println("Invalid pin");

			}
				
	}

}
