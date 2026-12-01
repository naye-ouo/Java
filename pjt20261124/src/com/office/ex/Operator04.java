package com.office.ex;

public class Operator04 {

	public static void main(String[] args) {
		
		/*
		 * 논리 연산자: 피연산자의 논리 값을 이용해서 연산을 진행한다.
		 * &&(and) : 피연산자 모두 true인 경우에는 결괏값이 true이다.
		 * ||(or) : 피연산자중 하나이상의 값이 true인 경우 결괏값이 true이다.
		 * !(not)  : 현재 상태를 부정하는 연산자이다.
		 */
		System.out.println((10 < 20 && 1 < 2)); // true && true => true
		System.out.println((10 < 20 && 1 > 2)); // true && false => false
		System.out.println((10 > 20 && 1 > 2)); // false && false => false
		
		System.out.println((10 < 20 || 1 < 2)); // true || true =>  true
		System.out.println((10 < 20 || 1 > 2)); // true || false =>  true
		System.out.println((10 > 20 || 1 > 2)); // false || false =>  false
		
		boolean result = (10 < 20) && (20 < 30) && (30 > 10);
		                //   true  &&  true
		                //         true         && true  
		                //                      true
		System.out.println("result: " + result);
		
		/*
		 * &&, || 연산자 우선순위가 달라요. (&& > ||)
		 */
		
		int num1 = 10;
		int num2 = 20;
		int num3 = 30;
		
		boolean rst = (num1 < num3) || (num2 < num3) && (num1 > num3);
		              //                    true     &&     false
		              //   true     ||              false
		              //           true
		
		System.out.println("rst: " + rst); // true
		
		/*
		 * 삼항(조건식) 연산자
		 * 
		 */
		
		int passScore = 80;
		int myScore = 90;
		
		String resultForExample = myScore >= passScore ? "SUCCESS" : "FAIL";
		System.out.println("resultForExample: " + resultForExample);
		
		// python
		/*
		 * resultForExample = true인경우 if 조건식 else false인경우
		 */
		
		
	}
	
	
}






