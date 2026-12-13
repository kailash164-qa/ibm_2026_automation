package com.org.seismic_automation;

import java.util.Scanner;

public class Student2 {
	
	
	private String name;
	private double marks;
	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	
	
	@Override
	public String toString() {
		return "Student2 [name=" + name + ", marks=" + marks + "]";
	}
	

	public Student2() {
		
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the marks:");
		double marks2=sc.nextDouble();
		
		Student2 s=new Student2();
		s.setName("kailash");
		s.setMarks(marks2);
		
		Student2 s2=new Student2();
		s2.setName("abc");
		s2.setMarks(marks2);
		
		System.out.println(s.getName()+":"+s.getMarks());

		System.out.println(s2.getName()+":"+s2.getMarks());
		
		
		
		
	}

}
