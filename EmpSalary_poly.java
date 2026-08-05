package com.java.basics;
class FullTime  {
	void calculateSalary()
	{
		System.out.println("Full Time Salary: 50,000");
	}
}
class PartTime extends FullTime{
	@Override
	void calculateSalary()
	{
		System.out.println("Part Time Salary: 25,000");
	}
}
class Contract extends FullTime{
	@Override
	void calculateSalary()
	{
		System.out.println("Contract Salary: 40,000");
	}
}

public class EmpSalary_poly {

	public static void main(String[] args) {
		FullTime obj=new FullTime();
		obj.calculateSalary();
		
		obj=new PartTime();
		obj.calculateSalary();
		
		obj=new Contract();
		obj.calculateSalary();

	}

}
