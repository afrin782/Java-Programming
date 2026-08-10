package com.java.basics;

import java.util.Scanner;

//2. Take 10 numbers as input and store them in an array.
public class ArrayUserInputIndex {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int[] arr=new int[10];
		
		System.out.println("Enter 10 Numbers: ");
		
		for(int i=0;i<arr.length;i++) { //elements from the user as input
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Numbers Are: ");
		
		for(int i=0;i<arr.length;i++) {//output
			System.out.println(arr[i]);
		}
		
		sc.close();
		
		
	}

}
