package com.office.constructor;

public class Student01 {
	
	// 속성이 무엇이 있을까?
	
	public String name;
	public int grade;
	private int age;
	private String major;
	
	// 생성자
	//public Student01() {
		
	//} -> 이거는 없어도 컴파일러가 알아서 챙겨줌 : 디폴트 생성자
	
	// 생성자 오버로딩 : 하나의 클래스에 생성자가 여러개 인 것
	// 
	public Student01(String name, int grade, int age, String major){
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.major = major;
	}
	
	public Student01(String name, int grade, int age){
		this.name = name;
		this.grade = grade;
		this.age = age;
	}
	
	
	// 기능이 무엇이 있을까?
	public void printInfo() {
		System.out.println("Name: " + name);
		System.out.println("Grade: " + grade);
		System.out.println("Age: " + age);
		System.out.println("Major: " + major);
	}
	
	// Getter method
	// age 라는 속성의 값을 외부에서 조회하는 메서드
	// 만드는 방법 : get + 속성명, 속성명의 첫 글자는 대문자로 변경
	public int getAge() {
		return age;
	}
	
	public String getMajor() {
		return major;
	}
	
	// Setter method
	// age 라는 속성의 값을 외부에서 설정하는 메서드
	// 만드는 방법 : set + 속성명, 속성명의 첫 글자는 대문자로 변경
	public void setAge(int age, String key) {
		if (key.equals("1234")) {
			this.age = age;
		} else {
			System.out.println("권한 문제로 학생의 나이를 변경할 수 없습니다.");
		}
	}
	
	
}
