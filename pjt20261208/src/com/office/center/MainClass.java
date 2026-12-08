package com.office.center;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		// 멤버를 조회하고 등록하는 기능 구현
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("1. 회원 등록    2. 회원 조회");
		int selctedMenuNum = scanner.nextInt();
		
		switch (selctedMenuNum) {
		case 1:
			//회원 등록
			break;
		
		case 2:
			//회원 조회
			break;
		
		}
		
		scanner.close();
	

	}
	
	
}
