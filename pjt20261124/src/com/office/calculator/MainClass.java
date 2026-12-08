package com.office.calculator;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		Calculator calculator = new Calculator();
		
		System.out.println("첫 번째 숫자 입력: ");
		calculator.firstNum = scanner.nextInt();
		
		System.out.println("연산자(+, -, *, /) 입력: ");
		calculator.operator = scanner.next();
		
		System.out.println("두 번째 숫자 입력: ");
		calculator.secondNum = scanner.nextInt();
		
		calculator.execute();
		
		scanner.close();
		
	}
	
}
