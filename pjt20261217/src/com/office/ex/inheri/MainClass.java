package com.office.ex.inheri;

public class MainClass {

	public static void main(String[] args) {
		
		ChildClass childClass = new ChildClass();
		
		int myMoney = childClass.money;
		System.out.println("myMoney: " + myMoney); // 1000
		
		//childClass.name; - private 이라 상속 불가
		//String myName = childClass.name; // protected 라서 상속 가능 근데 protected 거의 안씀
		//System.out.println("myName: " + myName);
		
		childClass.doDrive();
		//childClass.doDrink(); - private 이라 상속 불가
		
		childClass.doGoStop();
		//GrandParentsClass도 ParentsClass가 상속 받았기 때문에 가능
		//하나의 클래스는 하나의 클래스만 상속 받아야함 - 단일상속
		//자바언어는 C++과 달리 단일 상속만 가능하고 다중 상속은 불가하다
		
	}
	
}
