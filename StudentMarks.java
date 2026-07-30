package com.java.basics;

public class StudentMarks {
private int marks;

//setter
public void setMarks(int marks) {
	if(marks>0 && marks<=100) {
		this.marks=marks;
	}else {
		System.out.println("Invalid Marks");
	}
}

void display() {
	System.out.println("Marks: "+marks);
}
	public static void main(String[] args) {
		StudentMarks obj=new StudentMarks();
		
		obj.setMarks(98);
		obj.display();
		

	}

}
