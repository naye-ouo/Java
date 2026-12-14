package com.office.ex.member;

import java.util.HashMap;

public class MemberDao {

	HashMap<String, MemberDto> memberDB = new HashMap<String, MemberDto>();
	
	public int insertNewMember(MemberDto memberDto) {
		
		memberDB.put(memberDto.getMemID(), memberDto);
		
		return memberDB.get(memberDto.getMemID()) != null ? 1 : 0;
		
	}

	public MemberDto selctMemberByMemId(String memId) {
		
		MemberDto memberDto = memberDB.get(memId);
		
		return memberDto;
	}

}
