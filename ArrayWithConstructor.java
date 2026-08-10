package com.java.basics;

public class ArrayWithConstructor {
	
	int[] arr;
	
	ArrayWithConstructor()//constructor creates & initializes the array
	{
		arr=new int[5];
		arr[0]=10;
		arr[1]=20;
		arr[2]=30;
		arr[3]=40;
		arr[4]=50;
	}
	
	void display()//print array element
	{
		System.out.println("Array Element:");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}

	public static void main(String[] args)//creates an obj, automatically calls the object
	{
		ArrayWithConstructor obj=new ArrayWithConstructor();
		obj.display();
	}

}
