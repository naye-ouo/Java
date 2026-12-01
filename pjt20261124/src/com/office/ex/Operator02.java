package com.office.ex;

public class Operator02 {

	public static void main(String[] args) {
		
		/*
		 * 2. 할당 연산자(대입 연산자)
		 *    할당 연산자: =
		 *    복합대입 연산자: +=, -=, *=, /=, %=
		 *    자동증감 연산자: ++, --
		 */
		
		int number = 10;
		
		// += : + =
		number = number + 100;  // number = 10 + 100 ==> 110
		number += 100;
		number -= 100;
		number *= 100;
		number /= 100;
		number %= 100;
		
		int num = 1;
		System.out.println("num: " + num);
		
//		num = num + 1;
//		num += 1;
		num++;
		System.out.println("num: " + num); // 2
		
		num--;
		System.out.println("num: " + num); // 1
		
		// 자동증감 연산자에는 전위, 후위 연산자가 있다. 구분해서 사용해야 한다.
		int data = 10;
		System.out.println("data: " + data); // 10
		
		int result = 0;
		System.out.println("result: " + result); // 0
		
		/*
		result = data++;
		System.out.println("result: " + result); // 10
		System.out.println("data: " + data);	// 11
		*/
		
		result = ++data;
		System.out.println("result: " + result); // 11
		System.out.println("data: " + data);	// 11
		
		
	}
	
}
