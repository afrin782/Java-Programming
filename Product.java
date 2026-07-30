package com.java.basics;

public class Product {
private String productName;	
private int stock;

Product(String name,int stock){
	this.productName=name;
	this.stock=stock;
}

public void purchase(int quantity) {
	if(quantity <= stock) {
		stock = stock-quantity;
		System.out.println(quantity + "items purchased");
	}else {
		System.out.println("Not enough stocks available");
	}
}

void display() {
    System.out.println("Product: " + productName);
    System.out.println("Remaining Stock: " + stock);
}
	public static void main(String[] args) {
		Product obj=new Product("Books",10);
		
		obj.purchase(4);
		obj.display();

	}

}
