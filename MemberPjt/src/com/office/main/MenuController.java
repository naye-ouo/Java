package com.office.main;

import java.util.Scanner;

import com.office.member.MemberController;
import com.office.memo.MemoService;

public class MenuController {

	
	
	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		MemoService memoService = new MemoService();
		MemberController memberController = new MemberController(scanner, memoService);
		//MemoController memoController = new MemoController(scanner, memoService);
		
		while (systemFlag) {
			
			if (memberController.getLoginMember() == null) {
				
				System.out.println("===============메모 관리 프로그램===============");
				System.out.println(" ");
				System.out.println("0. 시스템 종료");
				System.out.println("1. 회원가입");
				System.out.println("2. 로그인");
				System.out.println(" ");
				System.out.println("================================================");
				System.out.println("메뉴 선택: ");
				
				int selectedMenuNumber = scanner.nextInt();
				
				switch (selectedMenuNumber) {
				
				case 0 : //시스템 종료
					
					systemFlag = false;
					System.out.println("시스템을 종료합니다.");
					
					break;
					
				case 1 : //회원 가입
					
					memberController.signup();
					
					break;
					
				case 2 : // 로그인
					
					memberController.login();
					
					break;
				
				}
				
			} else {
				
				System.out.println("===============메모 관리 프로그램===============");
				System.out.println();
				System.out.println("0. 시스템 종료");
				System.out.println("1. 로그아웃");
				System.out.println("2. 회원 정보 수정");
				System.out.println("3. 회원 탈퇴");
				System.out.println("4. 메모 작성");
				System.out.println("5. 메모 조회");
				System.out.println("6. 메모 수정");
				System.out.println("7. 메모 삭제");
				System.out.println();
				System.out.println("================================================");
				System.out.println("메뉴 선택: ");
				int selectedMenuNumber = scanner.nextInt();
				
				switch (selectedMenuNumber) {
				
				case 0 : // 시스템 종료
					
					systemFlag = false;
					System.out.println("시스템을 종료합니다.");
					
					break;
					
				case 1 : // 로그아웃
					
					memberController.logout();
					
				case 2 : // 회원 정보 수정
					
					memberController.modifyMember();
					
				}
				
			}
			
			
		}
		
		
	}

}
