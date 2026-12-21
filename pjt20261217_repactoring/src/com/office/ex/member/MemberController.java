package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	// 실행담당
	public void excute() {

		Scanner scanner = new Scanner(System.in);
		
		// 1. 데이터 생성 - insert into ...
		/*
		System.out.println("Input new member ID!!");
		String memId = scanner.next();

		System.out.println("Input new member PW!!");
		String memPw = scanner.next();

		System.out.println("Input new member MAIL!!");
		String memMail = scanner.next();

		MemberDto memberDto = new MemberDto(memId, memPw, memMail);
		MemberService memberService = new MemberService();

		int result = memberService.signup(memberDto);

		if (result > 0) {
			System.out.println("NEW MEMBER INSERT SUCCESS!");
		} else {
			System.out.println("NEW MEMBER INSERT FAIL!");
		}
		*/
		
		// 2. 데이터 조회 - select
		/*
		System.out.println(" Input member ID!!");
		String memId = scanner.next();
		
		System.out.println(" Input member PW!!");
		String memPw = scanner.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null);

		MemberService memberService = new MemberService();
		MemberDto selectedMemberDto = memberService.signIn(memberDto);
		
		if (selectedMemberDto != null) {
			System.out.println("SIGN IN SUCCESS BY " + memId + " / " + memPw);
		} else {
			System.out.println("Sorry! SIGN IN FAIL");
		}
		*/
		
		// 3. 데이터 수정 - update
		/*
		System.out.println("Input member ID!!");
		String memId = scanner.next();
		
		System.out.println("Input member PW for update!!");
		String memPw = scanner.next();
		
		System.out.println("Input member MAIL for update!!");
		String memMail = scanner.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, memMail);
		MemberService memberService = new MemberService();
		int result = memberService.modify(memberDto);
		
		if(result > 0) {
			
			System.out.println("UPDATE memPw AND memMail SUCCESS!!");
			
		} else {
			
			System.out.println("UPDATE memPw AND memMail FAIL!!");
			
		}
		*/
		
		// 4. 데이터 삭제  - delete
		/*
		System.out.println("Input member ID!!");
		String memId = scanner.next();
		
		MemberService memberService = new MemberService();
		int result = memberService.remove(memId);
		
		if (result > 0) {
			
			System.out.println("REMOVE MEMBER SUCCESS!!");
			
		} else {
			
			System.out.println("REMOVE MEMBER FAIL!!");
			
		}
		*/
		
		scanner.close();

	}

}
