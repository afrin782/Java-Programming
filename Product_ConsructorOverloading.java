package com.java.basics;

public class Product_ConsructorOverloading {
int productID;
String name; 
float price;	

Product_ConsructorOverloading()//default constructor
{
	productID=0;
	name="unknown";
	price=0;
}
Product_ConsructorOverloading(String name)//para.constructor
{
	productID=0;
	this.name=name;
	price=0;
}
Product_ConsructorOverloading(int productID,String name,float price)//para.constructor
{
	this.productID=productID;
	this.name=name;
	this.price=price;
}

void display()
{
	 System.out.println("Product ID: " +productID);
	 System.out.println("Product Name: " +name);
	 System.out.println("Price: " +price);
}

	public static void main(String[] args) {
		Product_ConsructorOverloading obj=new Product_ConsructorOverloading();
		Product_ConsructorOverloading obj1=new Product_ConsructorOverloading("Afrin");
		Product_ConsructorOverloading obj2=new Product_ConsructorOverloading(1,"Afsah",500.0f);
			
		obj.display();
		obj1.display();
		obj2.display();

	}

}
