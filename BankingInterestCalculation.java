package com.java.basics;

public class BankingInterestCalculation {

	public static void main(String[] args) {
		
		double principal = 75000;
		double rate = 6.5;
		double n = 3;
		
		// SI = npr/100
		double simpleInterest =  principal*rate*n/100;
		double maturityAmount = principal + simpleInterest;
		
		System.out.println("Simple Interest: " + simpleInterest);
		System.out.println("Final Maturity Amount: " + maturityAmount);
		

	}

}
