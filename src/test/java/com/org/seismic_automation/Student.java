package com.org.seismic_automation;

public class Student {
	
	private String name;
	private double marks;
	
	
	
	

	public Student(String name, double marks) {
		super();
		this.name = name;
		this.marks = marks;
	}





	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}





	@Override
	public String toString() {
		return "Student [name=" + name + ", marks=" + marks + "]";
	}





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





	public static void main(String[] args) {
		
		
		Student s=new Student();
		s.setName("kailash");
		s.setMarks(92.91);
		
		
		Student s2=new Student();
		s2.setName("abc");
		s2.setMarks(94.91);
		
		System.out.println(s.getName()+":"+s.getMarks());
		
		System.out.println(s2.getName()+":"+s2.getMarks());
	

	}

}
