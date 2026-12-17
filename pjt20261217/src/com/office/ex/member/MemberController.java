package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	// 실행담당
	public void excute() {

		Scanner scanner = new Scanner(System.in);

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

		scanner.close();

	}

}
