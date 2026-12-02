package com.office.ex;

import java.util.Scanner;

public class Loop_while {

	public static void main(String[] args) {
		
		// while 문
		// 어떤 조건을 만족할 때까지만 출력을 해라
		
		// while 문 기본 문법
		
		/*
		while (조건식) {
			반복 실행문
		}
		*/
		
		// num1 이 10보다 작을 때까지 num1을 출력하자.
		/*
		int num1 = 9;
		while (num1 < 10) {
			System.out.println("num1: " + num1);
			num1++;
		}
		*/
		
		/* 무한 루프 while 문
		while (true) {
			System.out.println("^^");
		}
		*/
		
		// 사용자가 1번을 선택하면 새로운 문제를 출제하고
		// 2번을 선택하면 프로그램을 종료한다.
		
		/*
		Scanner scanner = new Scanner(System.in);
		
		boolean flag = true;
		while (flag) {
			System.out.println("=========================================");
			System.out.println("원하는 번호를 선택하세요.");
			System.out.println("1. 새로운 문제 출력 \t 2. 프로그램 종료.");
			System.out.println("=========================================");
			
			int num = scanner.nextInt();
			if (num == 1) {
				System.out.println("새로운 문제 출제~~~~~");
			} else if (num == 2) {
				flag = false;
			}
		}
		
		scanner.close();
		*/
		
		// do ~ while: 처음 1회는 조건식의 결과와 무관하게 무조건 실행한다.
		
		// 1. 시음 차원에서 최초 1회 무료로 우유 배송한다.
		// 2. 고객은 우유맛을 보고 정기 배송을 유지할지 중단할지 결정한다.
		// 3. 정기 배송을 유지한다면 계속 배송하고, 그렇지 않다면 정기 배송을 중지한다.
		
		int condition = 0;
		
		Scanner scanner = new Scanner(System.in);
		
		do {
			System.out.println("우유를 배송한다.");
			System.out.println("정기 배송 진행 여부를 선택한다.");
			System.out.println("===============================");
			
			System.out.println("1. 맛있다. \t 2.맛없다.");
			condition = scanner.nextInt();
			
		} while (condition == 1);
		
		scanner.close();
		
		
		
	}
	
}
