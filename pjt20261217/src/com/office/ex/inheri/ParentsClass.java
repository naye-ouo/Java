package com.office.ex.inheri;

public class ParentsClass extends GrandParentsClass {

	public int money = 1000;
	private String name = "홍길동";
	
	public void doDrive() {
		
		System.out.println("운전 가능!!");
		
	}
	
	private void doDrink() {
		
		System.out.println("약주 가능!!");
		
	}
	
}
