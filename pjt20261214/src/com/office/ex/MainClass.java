package com.office.ex;

import java.util.Scanner;

import com.office.ex.member.MemberController;
import com.office.ex.member.MemberDao;
import com.office.ex.member.MemberService;
import com.office.ex.memo.MemoController;
import com.office.ex.memo.MemoDao;
import com.office.ex.memo.MemoService;

public class MainClass {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		CurrentSignlnedID currentSignlnedID = new CurrentSignlnedID();
		
		MemberDao memberDao = new MemberDao();
		
		MemberController memberController = 
				new MemberController(
						scanner, 
						new MemberService(memberDao),
						currentSignlnedID);
		
		// Set Dummy Data 실사용 전 주석처리 요청
		DummyData dummyData = new DummyData();
		dummyData.injectDummyData(memberDao);
		
		MemoController memoController = 
				new MemoController(
						scanner,
						new MemoService(new MemoDao()),
						currentSignlnedID);
		
		while (systemFlag) {

			if (currentSignlnedID.getSignInedMemberId() == null) {
				
				System.out.println("1. 회원서비스    99.시스템종료");
				
			} else {

				System.out.println("1. 회원서비스    2. 메모서비스    99.시스템종료");
				
			}
	
			int selectedMenuNum = scanner.nextInt();

			switch (selectedMenuNum) {

			case 1: // 멤버 서비스
				
				memberController.execute();
				
				break;

			case 2: // 메모 서비스 : 현재 로그인이 되어있는가? Y-> 진입 가능

				memoController.execute();
				
				break;

			case 99: // 시스템 종료

				systemFlag = false;
				System.out.println("시스템을 종료합니다.");

				break;

			}

		}

		scanner.close();

	}

}
