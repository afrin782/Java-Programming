package com.java.basics;
public class Array_RemoveDuplicateSorted {
	public static int removeDuplicates(int[] arr)
	{
		if(arr.length == 0) return 0;
		int j=0;//index of unique elements
		//bubble sort,compare,swap,incre
		for(int i=1; i<arr.length;i++) {
			if(arr[i] != arr[j]) {
				j++;//increment the value
				arr[j] = arr[i];//swap
			}
		}
		return j+1; //new length of unique elements
	}
	public static void main(String[] args) {
		int[] arr= {1,2,2,3,3,4,5,5};//user input
		int length = removeDuplicates(arr); //{1,2,3,4,5,5};
		
		System.out.println("Array after removing duplicates:");
		for(int i=0;i<length;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}
}
