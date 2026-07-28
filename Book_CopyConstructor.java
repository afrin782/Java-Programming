package com.java.basics;

public class Book_CopyConstructor {
	String title;
	String author;
	double price;
	
Book_CopyConstructor(String t,String a,double p)
{
	this.title=t;
	this.author=a;
	this.price=p;
}
Book_CopyConstructor(Book_CopyConstructor obj)//CopyConstructor
{
	title=obj.title;
	author=obj.author;
	price=obj.price;
}

void display()
{
	System.out.println("Title: "+title);
	System.out.println("Author: "+author);
	System.out.println("Price: "+price);
}

	public static void main(String[] args) {
		Book_CopyConstructor obj=new Book_CopyConstructor("The White Tiger","Aravind",500);
		Book_CopyConstructor obj1=new Book_CopyConstructor(obj);
		
		System.out.println("Original Book:");
		obj.display();
		System.out.println();
		System.out.println("Copied Book:");
		obj1.display();

	}

}
