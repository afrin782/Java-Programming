package com.java.basics;

public class EmployeeSalary {
private String name;
private int salary;

EmployeeSalary(String name, int salary) {
        this.name = name;
        setSalary(salary);
    }

//setter
public void setSalary(int sal) {
	if(sal>0) {
		this.salary=sal;
	}else {
		System.out.println("Invalid Salary");
	}
}

void display() {
	System.out.println("Employee Name: "+name);
	System.out.println("Salary: "+salary);
}

public static void main(String[] args) {
		EmployeeSalary obj=new EmployeeSalary("Afrin",48000);
		
		obj.display();
		
		obj.setSalary(25000);
		obj.display();
		
		obj.setSalary(-25000);


	}

}
