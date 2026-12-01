package com.office.ex;

import java.util.Scanner;

public class Condition_switch {

	public static void main(String[] args) {
		
		// 제어문 -> 조건문 -> switch ~ case 문 : 다중 비교

		// NORMAL : 가입기간 5년 이하
		// VIP : 가입기간 5년 초과 10년 이하
		// VVIP :  가입기간 10년 초과 
		
		String userGrade = "VIP";
		
		// if 문을 사용한다면
		
		/*
		if (userGrade.equals("NORMAL")) {
			System.out.println("가입기간 5년 이하");
		} else if (userGrade.equals("VIP")) {
			System.out.println("가입기간 5년 초과 10년 이하");
		} else if (userGrade.equals("VVIP")) {
			System.out.println("가입기간 10년 초과 ");
		}
		*/
		
		// switch 문 사용
		
		userGrade = "VIP";
		
		switch(userGrade) {
		case "NORMAL":
			System.out.println("가입기간 5년 이하");
			break;
		case "VIP":
			System.out.println("가입기간 5년 초과 10년 이하");
			break;
		case "VVIP":
			System.out.println("가입기간 10년 초과 ");
			break;
		default: // 옵션 사항, 항상 끝에 있을 필요는 없음 하지만 맨 끝에 놓는 걸 권장 
			System.out.println("나머지 경우");
		}
		
		//break : 해당 case의 실행을 마치고 switch 문 전체를 빠져나오게 만드는 역할
		//        맨 아래의 실행문에는 break 생략이 가능
		
		
		// 사용자가 1번을 선택하면 'saving mode'
		// 사용자가 2번을 선택하면 'shutdown'
		// 사용자가 3번을 선택하면 'restart'
		
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Select the system out mode you want.");
		System.out.println("1. Power saving mode");
		System.out.println("2. System shutdown");
		System.out.println("3. System restart");
		
		int sstCtlNum = scanner.nextInt();
		
		switch (sstCtlNum) {
		
		case 1:          //Power saving mode
			System.out.println("do - Power saving mode");
			break;
		
		case 2:          //System shutdown
			System.out.println("do - System shutdown");
			break;
		
		case 3:          //System restart
			System.out.println("do - System restart");
			break;	
		}
		
		// case 에 변수를 넣을 수는 없음 상수 처리해야하거나 리터럴 상수만 가능 or 정수
		// 실수는 가비지 데이터 때문에 사용할 수 없음
		
		// 실행문이 같다면 중첩해서 사용도 가능함
		
//		case 2:
//		case 3:
//			System.out.println("do - System shutdown");
//			break;
		
		
	}
	
}
