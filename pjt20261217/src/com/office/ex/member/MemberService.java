package com.office.ex.member;

public class MemberService {

	public int signup(MemberDto memberDto) {
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
		
	}

}
