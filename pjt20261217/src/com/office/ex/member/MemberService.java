package com.office.ex.member;

public class MemberService {

	public int signup(MemberDto memberDto) {
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
		
	}

	public MemberDto signIn(MemberDto memberDto) {
		
		MemberDao memberDao = new MemberDao();
		MemberDto selectedMemberDto = memberDao.selectMemberByMemIdAndMemPw(memberDto);
		// selectedMemberDto : null or !null
		
		if (selectedMemberDto != null) {
			System.out.println("SIGN IN SUCCESS");
			
			return selectedMemberDto;
			
		} else {
			System.out.println("SIGN IN FAIL");
			
			return null;
		}
		
		
		
	}

	public int modify(MemberDto memberDto) {
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.updateBymemId(memberDto);
		
		if (result > 0) {
			
			System.out.println("UPDATE SUCCESS FOR memPw, memMail");
			
		} else {
			
			System.out.println("Sorry!! UPDATE SUCCESS FOR memPw, memMail");
			
		}
		
		return result;
		
	}

	public int remove(String memId) {
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.deleteMemberByMemId(memId);
		
		if (result > 0) {
			
			System.out.println("DELETE MEMBER SUCCESS FOR " + memId);
			
		} else {
			
			System.out.println("DELETE MEMBER FAIL FOR " + memId);
			
		}
		
		return result;
		
	}

}
