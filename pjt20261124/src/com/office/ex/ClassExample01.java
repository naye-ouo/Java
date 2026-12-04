package com.office.ex;

public class ClassExample01 {

	public static void main(String[] args) {
		
		// 객체 지향 프로그래밍(OOP, Object-Oriented Programming)
		
		// 프로그램에서 객체는 클래스로 부터 생성이 된다.
		
		// 객체는 어떻게 만드느냐? -> 클래스를 생성해야함
		// Television 클래스 생성
		
		// Television 클래스로 부터 객체를 생성하는 방법은
		
		//new : 객체 생성 연산자
		new Television();
		
		// 클래스명 변수명 = new 클래스명();
		Television t1 = new Television();
		Television t2 = new Television();
		// 레퍼런스 타입임
		
		// . 은 도트 접근 연산자
		System.out.println("t1.color: " + t1.color);
		System.out.println("t1.weight: " + t1.weight);
		System.out.println("t1.size: " + t1.size);
		
		t1.switchOnOff();
		t1.upVolum();
		t1.downVolum();
		
		t1.color = "Red";
		System.out.println("t1.color: " + t1.color);
		
		
	}
	
}
