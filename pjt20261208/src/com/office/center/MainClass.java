package com.office.center;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		// 멤버를 조회하고 등록하는 기능 구현을 해야함
		
		// 전역으로 뺌
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		CenterDB centerDB = new CenterDB();
		
		//------------------------------------------------------------
		
		while (systemFlag) {
			
			System.out.println("1. 회원 등록    2. 회원 조회    99.시스템종료");
			int selctedMenuNum = scanner.nextInt();
			
			// 지역 변수
			String memId;
			String memPw;
			
			switch (selctedMenuNum) {
			case 1:
				//회원 등록
				
				System.out.println("Input new member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new member PW!!");
				memPw = scanner.next();
				
				System.out.println("Input new member Mail!!");
				String memMail = scanner.next();
				
				System.out.println("Input new member PHONE!!");
				String memPhone = scanner.next();
				
				Member newMember = new Member(memId, memPw, memMail, memPhone);
				
				centerDB.addNewMember(newMember);
				
				// 입력 받은 걸 전산의 DB 에 저장해야함 -> 데이터의 연속성
				// 지금은 DB 를 배우지 않았으니 배열을 이용할 거임
				// 다만 배열은 크기가 한 번 정해지면 절대 수정 불가
				// 배열의 단점을 보완하기 위해서 탄생한 클래스가 있음
				// ==> ArrayList / index 를 이용하여 관리함
				// 크기를 가변적으로 변경해서 사용할 수 있음
				
				break;
			
			case 2:
				//회원 조회
				
				System.out.println("Input current member ID!!");
				memId = scanner.next();
				
				System.out.println("Input current member PW!!");
				memPw = scanner.next();
				
				Member currentMember = new Member(memId, memPw, null, null);
				
				centerDB.searchMember(currentMember);
				
				break;
				
			case 99:
				//시스템 종료
				
				System.out.println("System out! Good bye~");
				systemFlag = false;
				
				break;
			
			}	
		}
				
		scanner.close();

	}
	
	
}
