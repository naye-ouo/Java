package com.office.ex.member;

public class MemberService {
	// 비즈니스 업무 처리 클래스
	
	public int signup(MemberDto memberDto, MemberDao memberDao) {
		
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
	}

	public int signIn(MemberDto memberDto2, MemberDao memberDao) {
		
		int result = memberDao.searchMemberByMemIdAndMemPw(memberDto2);
		
		return result;
	}
}
