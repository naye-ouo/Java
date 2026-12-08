package com.office.constructor;

public class Car01 {

	// 속성
	// 그냥 일단 private 하셈 공개하고 싶은게 있다면 getter 와 setter 만드셈
	private int size;			// 사이드
	private int displacement;	// 배기량
	private int price;			// 가격
	private int weight;			// 무게
	private String name;		// 이름
	
	// 기능
	
	// 디폴트는 그냥 컨+스
	public Car01() {
		
	}
	
	// 우클릭 -> Source -> General Constructor using Field
	public Car01(int size, int displacement, int price, int weight, String name) {
		this.size = size;
		this.displacement = displacement;
		this.price = price;
		this.weight = weight;
		this.name = name;
	}

	public Car01(int size, int displacement) {
		super();
		this.size = size;
		this.displacement = displacement;
	}

	
	// Getters & Setters
	// 우클릭 -> Source -> General Getters & Setters
	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public int getDisplacement() {
		return displacement;
	}

	public void setDisplacement(int displacement) {
		this.displacement = displacement;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
	
	
}
