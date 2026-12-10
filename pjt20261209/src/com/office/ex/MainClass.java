package com.office.ex;

public class MainClass {

	public static void main(String[] args) {
		
		int num = 10;
		// long, double, char ......
		
		Student student1 = new Student();
		
		IStudent student2 = new Student();
		
		IFirefighter student3 = new Student();
		student3.outFire();
		
		
	}
	
}
