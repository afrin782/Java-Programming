package com.java.basics;

import java.util.Scanner;

public class MultiDimensionalArray {

	public static void main(String[] args) {
		int[][] arr=new int[3][3];//row column
		//A 2D array is an array of arrays
		//Each row can have different column sizes (jagged array)(3*4)
		//Access format: array[row][column]
		//Mostly used in matrix operations, tables, games, grids
		Scanner sc=new Scanner(System.in);
		int rows,cols;
		
		System.out.print("Enter number of rows: ");
		rows=sc.nextInt();
		System.out.print("Enter number of columns: ");
		cols=sc.nextInt();
		int[][] arr1=new int[rows][cols];
		System.out.print("Enter array elements: ");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				arr1[i][j] = sc.nextInt();
			}
		}
		System.out.println("Array elements are: ");
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				System.out.print(arr1[i][j]+ " ");
			}
			System.out.println();
		}
		sc.close();
		
		//Access the element
		int[][] myNumbers = { {1,2,3,4}, {5,6,7} };
		System.out.println("Print "+myNumbers[1][2]);
		
		//changes the element
		int[][] myNumbers1 = { {1,2,3,4}, {5,6,7} };
		myNumbers[1][2] = 9;
		System.out.println("Changes "+myNumbers[1][2]);//ouput 9 instead of 7
	}

}
