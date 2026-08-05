package com.java.basics;
class Toll{
	void amount()
	{
		System.out.println("Toll Charge payed");
	}
}
class Car extends Toll{
	@Override
	void amount()
	{
		System.out.println("Car: 200");
	}
}
class Bus extends Toll {
	@Override
	void amount()
	{
		System.out.println("Bus: 300");
	}
}
class Truck extends Toll{
	@Override
	void amount()
	{
		System.out.println("Truck: 250");
	}
}
class Bike extends Toll{
	@Override
	void amount()
	{
		System.out.println("Bike: 100");
	}
}

public class OverridePoly_TollSystem {

	public static void main(String[] args) {
		//Toll T;
		
		Toll obj=new Toll();
		obj.amount();
		
		obj=new Car();
		obj.amount();
		
		obj=new Bus();
		obj.amount();
		
		obj=new Truck();
		obj.amount();
		
		obj=new Bike();
		obj.amount();

	}

}