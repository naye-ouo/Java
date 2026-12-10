package com.office.ex.calculator;

public class CalMul implements ICalOperator {

	// 곱셈
	private void calMul(int n1, int n2) {
		int result = n1 * n2;
		System.out.println("result: " + result);
		
	}

	@Override
	public void operate(int n1, int n2) {
		calMul(n1, n2);
		
	}
		
}
