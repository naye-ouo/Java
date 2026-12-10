package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	// 사용자 요청 분석 클래스
	
	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		String memId = null;
		String memPw = null;
		String memMail = null;
		String memPhone = null;
		
		MemberService memberService = new MemberService();
		MemberDao memberDao = new MemberDao();
		
		
		while (systemFlag) {
			
			System.out.println("1. sign-up    2. sign-in    99.shutdown");
			int selectedMenuNumber = scanner.nextInt();
			
			switch(selectedMenuNumber) {
				
				case 1: // SIGNUP(회원가입)
					
					System.out.println("Input new member ID!!");
					memId = scanner.next();
					
					System.out.println("Input new member PW!!");
					memPw = scanner.next();
					
					System.out.println("Input new member MAIL!!");
					memMail = scanner.next();
					
					System.out.println("Input new member PHONE!!");
					memPhone = scanner.next();
					
					MemberDto memberDto = new MemberDto(memId, memPw, memMail,memPhone);

					int resultForSignUP = memberService.signup(memberDto, memberDao);
					
					if (resultForSignUP > 0) { // MMI : controller <--> service 가 어떠한 관계를 맺었다.
						System.out.println("SIGNUP SUCCESS!!");
					} else {
						System.out.println("SIGNUP FAIL!!");
					}
					
					break;
				
				case 2: // SIGNIN(로그인)
					
					System.out.println("Input member ID!!");
					memId = scanner.next();
					
					System.out.println("Input member PW!!");
					memPw = scanner.next();
					
					MemberDto memberDto2 = new MemberDto(memId, memPw, null, null);
					
					int resultForSignIn = memberService.signIn(memberDto2, memberDao);
					
					if (resultForSignIn > 0) {
						System.out.println("SIGNIN SUCCESS!!");
					} else {
						System.out.println("SIGNIN FAIL!!");
					}
					
					break;
					
				case 99: // SHUTDOWN(종료)
					
					systemFlag = false;
					
					break;
					
			
		}
		
		
		}
		
		scanner.close();
		
	}
	
}
