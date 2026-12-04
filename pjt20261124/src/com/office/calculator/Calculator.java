package com.office.calculator;

public class Calculator {

	// 속성
	int firstNum = 0;
	String operator = "";
	int secondNum = 0;
	int result = 0;
	
	
	// 기능
	public void addFunction() {
		result = firstNum + secondNum;
		System.out.println(result);
	}
	
	public void subFunction() {
		result = firstNum - secondNum;
		System.out.println(result);
	}
	
	public void mulFunction() {
		result = firstNum * secondNum;
		System.out.println(result);
	}
	
	public void divFunction() {
		result = firstNum / secondNum;
		System.out.println(result);
	}
	
	public void execute() {
		
		switch (operator) {
		case "+":
			addFunction();
			break;
		
		case "-":
			subFunction();
			break;
		
		case "*":
			mulFunction();
			break;
		
		case "/":
			divFunction();
			break;

		}
		
	}
	
	
	
}
