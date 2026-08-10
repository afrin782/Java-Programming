package com.java.basics;

import java.util.Scanner;

public class Array_UserInput {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();//input from the user
		
		//datatype[] arrayName=new datatype[size];
		int[] arr=new int[size];//correct array of object
		int sum=0;
		
		for(int i=0;i<size;i++)//elements from the user as input
		{
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<size;i++)//output
		{
			System.out.println(arr[i]);
		}
		
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		
		{
			System.out.println("sum is "+sum);
		}
		
		sc.close();
		
	}
}
