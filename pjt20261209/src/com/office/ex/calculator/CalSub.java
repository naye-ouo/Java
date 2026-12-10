package com.office.ex.calculator;

public class CalSub implements ICalOperator {

	// 뺄셈
	private void calSub(int n1, int n2) {
		int result = n1 - n2;
		System.out.println("result: " + result);
		
	}

	@Override
	public void operate(int n1, int n2) {
		calSub(n1, n2);
		
	}
		
}
