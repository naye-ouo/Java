package com.office.member;

import com.office.memo.MemoService;

public class MemberService {

	private MemberDao memberDao = new MemberDao();
	private MemoService memoService;

	// 생성자
	public MemberService(MemoService memoService) {
		this.memoService = memoService;
	}

	// 회원가입
	public int signup(MemberDto memberDto) {

		int result = memberDao.insertNewMember(memberDto);

		return result;

	}

	// 로그인
	public MemberDto login(String inputId, String inputPw) {

		MemberDto selectedMemberDto = memberDao.login(inputId, inputPw);
		// selectedMemberDto : null or !null

		if (selectedMemberDto != null) {
			System.out.println("SIGN IN SUCCESS");

			return selectedMemberDto;

		} else {
			System.out.println("SIGN IN FAIL");
			
			return null;
		}

	}

	// 비밀번호 수정
	public int modifyPassword(MemberDto loginMember, String newPw) {
		
		int result = member
		
	}

}
