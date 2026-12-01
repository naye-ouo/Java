package com.office.ex;

public class Condition_if {
	
	public static void main(String[] args) {
		
		// 제어문 -> 조건문 -> if문
		
		// if : ~ 라면 => 특정 조건에 만족한다면 특정 실행문을 실행해라! 
		
		/*
		if (조건식) {
			조건식의 결과가 참인 경우 실행하는 실행문
		}
		*/
		
		// 나의 시험 성적이 80 이상이면 상을 받는다.
		
		int myScore = 90;
		if (myScore >= 80) {
			System.out.println("상을 받는다.");
		}
		
		// 로그인 : ID 와 PW 가 일치하면 로그인 성공!
		
		String myId = "gildong";
		String myPw = "1234";
		
//		if (myId.equals("gildong") && myPw.equals("1234")) {
//			System.out.println("LOGIN SUCCESS!!");
//		}
		
		// 로그인 : ID 와 PW 가 일치하면 "로그인 성공!" 을 출력하고,
		//			그렇지 않으면 "로그인 실패!" 를 출력하자!
		
		if (myId.equals("gildong") && myPw.equals("1234")) {
			System.out.println("LOGIN SUCCESS!!");
		}
		
		if (!myId.equals("gildong") || !myPw.equals("1234")) {
			System.out.println("LOGIN FAIL!!");
		}
		
		// if ~ else문 양자택일
		
		if (!myId.equals("gildong") || !myPw.equals("1234")) {
			System.out.println("LOGIN SUCCESS!!");
		} else {
			System.out.println("LOGIN FAIL!!");
		}
	
		// 나의 시험 성적이 80 이상이면 엄마가 장난감을 사주시고,
		// 80미만이면 회초리를 드신다.
		
		myScore = 90;
		
		if(myScore >= 80) {
			System.out.println("장난감 획득!!");
		} else {
			System.out.println("회초리 획득...");
		}
		
		// if : 단일비교에 사용
		// else :  양자택일 일 때 사용
		// if ~ else if문 : 다중 비교
		
		// 시험 성적이 90 이상이면 		  'A' 학점
		// 시험 성적이 80 이상 90미만이면 'B' 학점
		// 시험 성적이 70 이상 80미만이면 'C' 학점
		// 시험 성적이 60 이상 70미만이면 'D' 학점
		// 시험 성적이 60 미만이면 		  'F' 학점	
		
		myScore = 85;
		
		if (myScore >= 90) {
			System.out.println("A");
			
		} else if (myScore >= 80) {
			System.out.println("B");
			
		} else if (myScore >= 70) {
			System.out.println("C");
			
		} else if (myScore >= 60) {
			System.out.println("D");
		} else {
			System.out.println("F");
		}
		
		
		
		
		
		
		
		
	}
}
