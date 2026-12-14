package com.office.ex.member;

import java.util.Scanner;

import com.office.ex.CurrentSignlnedID;

public class MemberController {

	private Scanner scanner;
	private MemberService memberService;
	private CurrentSignlnedID currentSignlnedID;

	// 생성자 - 누군가가 나를 만들 때 이런 것들이 필요하다
	public MemberController(Scanner scanner, MemberService memberService, CurrentSignlnedID currentSignlnedID) {
		this.scanner = scanner;
		this.memberService = memberService;
		this.currentSignlnedID = currentSignlnedID;
	}

	public void execute() {
		// 회원 서비스

		boolean memberServiceFlag = true;

		while (memberServiceFlag) {

			if (currentSignlnedID.getSignInedMemberId() == null) {

				System.out.println("1. 회원가입    2. 로그인    99.돌아가기");

			} else {

				System.out.println("1. 로그아웃    2. 정보수정    3. 회원탈퇴    99.돌아가기");

			}

			int selectedMenuNum = scanner.nextInt();

			String memId;
			String memPw;
			String memMail;
			String memPhone;

			switch (selectedMenuNum) {

			case 1: // 회원가입 요청

				System.out.println("사용하실 아이디를 입력해주세요.");
				memId = scanner.next();

				System.out.println("사용하실 비밀번호를 입력해주세요.");
				memPw = scanner.next();

				System.out.println("사용중이신 메일을 입력해주세요.");
				memMail = scanner.next();

				System.out.println("사용중이신 전화번호를 입력해주세요.");
				memPhone = scanner.next();

				memberService.signup(new MemberDto(memId, memPw, memMail, memPhone));
				// 이런 식으로 메서드에 바로 새로운 객체 생성 값을 줌으로써
				// 불필요한 레퍼런스 변수 생성을 줄일 수 있음

				break;

			case 2: // 로그인

				System.out.println("아이디를 입력해주세요.");
				memId = scanner.next();

				System.out.println("비밀번호를 입력해주세요.");
				memPw = scanner.next();

				String signInedMemberId = memberService.signin(new MemberDto(memId, memPw));
				
				currentSignlnedID.setSignInedMemberId(signInedMemberId);

				break;

			case 3: // 로그아웃

				currentSignlnedID.setSignInedMemberId(null);
				
				break;

			case 4: // 정보수정
				
				// 직접 해보기
				
				break;

			case 5: // 회원탈퇴

				// 직접 해보기
				
				break;

			case 99: // 돌아가기

				memberServiceFlag = false;
				System.out.println("이전 메뉴로 돌아갑니다.");

				break;
			}

		}

	}

}
