package com.java.basics;

import java.util.Scanner;

public class CashWithdrawal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int balance = 10000;

        System.out.print("Enter PIN: ");
        int userPin = sc.nextInt();

        System.out.print("Enter Amount: ");
        int amount = sc.nextInt();

        if (userPin == pin) {
        	
            if (amount <= balance) 
            	
                if (amount % 100 == 0) 
                    System.out.println("Withdrawal Successful");
                else 
                    System.out.println("Amount should be a multiple of 100");
                
                
             else 
                System.out.println("Insufficient Balance");
            
        } 
        else {
            System.out.println("Incorrect PIN");
        }

        sc.close();
    }
}
