package com.office.member;

import java.util.Scanner;
import com.office.memo.MemoService;

public class MemberController {

	private Scanner scanner;
	private MemberService memberService;

	private MemberDto loginMember = null;

	public MemberDto getLoginMember() {
		return loginMember;
	}

	//생성자
	public MemberController(Scanner scanner, MemoService memoService) {
		this.scanner = scanner;
		this.memberService = new MemberService(memoService);
	}

	//회원가입
	public void signup() {
		
		System.out.println("사용하실 아이디를 입력해주세요.");
		String memId = scanner.next();

		System.out.println("사용하실 비밀번호를 입력해주세요.");
		String memPw = scanner.next();

		System.out.println("사용하실 닉네임을 입력해주세요.");
		String memName = scanner.next();

		System.out.println("사용하실 이메일 입력해주세요.");
		String memMail = scanner.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, memName, memMail);
		
		int signupResult = memberService.signup(memberDto);
		
		if (signupResult > 0) {
			System.out.println("회원가입에 성공하였습니다!");
		} else {
			System.out.println("이미 존재하는 아이디입니다.");
		}
		
	}

	//로그인
	public void login() {
		
		System.out.println("아이디를 입력해주세요.");
		String inputId = scanner.next();

		System.out.println("비밀번호를 입력해주세요.");
		String inputPw = scanner.next();
		
		loginMember = memberService.login(inputId, inputPw);

		if (loginMember != null) {
			System.out.println(loginMember.getMemName() + " 님, 환영합니다!");
		} else {
			System.out.println("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		
	}

	//로그아웃
	public void logout() {
		
		System.out.println("로그아웃이 완료되었습니다.");
		loginMember = null;
		
	}

	//회원 정보 수정
	public void modifyMember() {
		
		System.out.println("===============회원 정보 수정===============");
		System.out.println();
		System.out.println("0. 돌아가기");
		System.out.println("1. 비밀번호 수정");
		System.out.println("2. 닉네임 수정");
		System.out.println("3. 이메일 수정");
		System.out.println();
		System.out.println("============================================");
		System.out.println("메뉴 선택: ");

		int selectedMenuNumber = scanner.nextInt();
		
		switch (selectedMenuNumber) {
		
		case 0:
			
			break;

		case 1: // 비밀번호 수정
			
			System.out.println("새로운 비밀번호를 입력해주세요.");
			String newPw = scanner.next();
			
			memberService.modifyPassword(loginMember, newPw);
			
			
			break;
			
			
		}
		
	}

}
