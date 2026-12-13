package com.office.member;

import java.util.HashMap;

public class MemberDao {

	private HashMap<String, MemberDto> memberMap = new HashMap<>();
	
	//중복 ID 확인
	public boolean checkDuplicateId(String memId) {
		
		boolean result = memberMap.containsKey(memId);
		return result;
	}
	
	//회원 추가
	public void insertMember(MemberDto memberDto) {
		
		memberMap.put(memberDto.getMemId(), memberDto);
		
	}
	
	//회원 찾기(Id 찾기)
	public MemberDto findMember(String inputId) {
		
		MemberDto result = memberMap.get(inputId);
		return result;
	
	}
	
	//회원 삭제
	public void deleteMember(String inputId) {
		memberMap.remove(inputId);
	}
}
