package com.java.basics;
abstract class Employee {

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    abstract void calculateSalary();
}

class FullTimeEmployee extends Employee {

    FullTimeEmployee(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Salary: Rs.50000");
    }
}

class PartTimeEmployee extends Employee {

    PartTimeEmployee(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Salary: Rs.20000");
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(int id, String name) {
        super(id, name);
    }

    void calculateSalary() {
        System.out.println("Salary: Rs.30000");
    }
}

public class SalaryCalculation_Abstract {

	public static void main(String[] args) {
		Employee e1 = new FullTimeEmployee(101, "Afrin");
        e1.displayDetails();
        e1.calculateSalary();

        System.out.println();

        Employee e2 = new PartTimeEmployee(102, "Fathima");
        e2.displayDetails();
        e2.calculateSalary();

        System.out.println();

        Employee e3 = new ContractEmployee(103, "Beevi");
        e3.displayDetails();
        e3.calculateSalary();
    }
}