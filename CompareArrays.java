package com.java.basics;

public class CompareArrays {
	
	public static void compareArrays(int[] intArray,String[] strArray)//method
	{
		System.out.println("Matching Elements");
		
		for(int i=0; i < intArray.length; i++)
		{
			String intAsString = String.valueOf(intArray[i]);
			
			for(int j=0; j < strArray.length; j++)
			{
				if(intAsString.equals(strArray[j])) {
					System.out.println("Match Found: "+intAsString +"== "+strArray[j]);
				}
			}
		}
	}

	public static void main(String[] args) {
		int[] numbers= {1,2,3,10,20};
		String[] words = {"3","10","apple","2","30"};
		
		compareArrays(numbers,words);//method as value

	}
}
