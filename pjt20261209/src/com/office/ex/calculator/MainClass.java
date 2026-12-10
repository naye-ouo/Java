package com.office.ex.calculator;

public class MainClass {

	public static void main(String[] args) {
		
		Calculator calculator = new Calculator();
//		calculator.calAdd(20, 10);
//		calculator.calSub(20, 10);
//		calculator.calMul(20, 10);
//		calculator.calDiv(20, 10);
		
		calculator.operate(20, 10, new CalAdd());
		calculator.operate(20, 10, new CalSub());
		calculator.operate(20, 10, new CalMul());
		calculator.operate(20, 10, new CalDiv());
		
	}
	
}
