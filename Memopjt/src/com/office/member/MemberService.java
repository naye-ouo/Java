package com.office.member;

import com.office.memo.MemoService;

public class MemberService {

	private MemberDao memberDao = new MemberDao();
	private MemoService memoService;
	
	// 생성자
	public MemberService(MemoService memoService){
		this.memoService = memoService;
	}

	public int signup(MemberDto memberDto) {
	// 중복 ID 확인 요청
		String memId = memberDto.getMemId();
		boolean duplicateResult = memberDao.checkDuplicateId(memId);
		
		// 디버깅 임시
		// System.out.println("전달받은 ID : " + memId);
		// System.out.println("중복 검사 결과 :" + duplicateResult);
		
		if (duplicateResult == true) {
			
			return 0; // 중복 ID 있음 회원가입 실패
			
		} else {
			
			memberDao.insertMember(memberDto);
			memoService.createMemoList(memId);
			
			return 1; // 중복 ID 없음 회원가입 성공 HashMap 에 추가, 메모리스트 생성
		}

	}
	
	public MemberDto login(String inputId, String inputPw) {
	// 입력한 ID, 비밀번호와 기존 정보 비교
		MemberDto foundMember =  memberDao.findMember(inputId);
		
		if (foundMember == null) {
			return null;
		}
		
		if (inputPw.equals(foundMember.getMemPw())) {
			return foundMember;
		} else {
			return null;
		}
	
	}
	
	public void withdrawMember(MemberDto loginMember) {
	// 회원 탈퇴, 메모리스트 삭제
		memberDao.deleteMember(loginMember.getMemId());
		memoService.deleteMemoList(loginMember.getMemId());
	}
	
	
	public boolean checkEmail(MemberDto memberDto, String inputMail) {
	// 입력한 MAil 을 기존 정보와 비교. 반환값 : boolean
		return inputMail.equals(memberDto.getMemMail());
	}
	
	public boolean checkPassword(MemberDto memberDto, String inputPw) {
	// 입력한 PW 을 기존 정보와 비교. 반환값 : boolean
		 return inputPw.equals(memberDto.getMemPw());
	}

	public void modifyPassword(MemberDto memberDto, String newPw) {
	// 새로운 비밀번호로 변경
		memberDto.setMemPw(newPw);
	}

	public void modifyName(MemberDto memberDto, String newName) {
	// 새로운 닉네임으로 변경
		memberDto.setMemName(newName);
	}

	public void modifyMail(MemberDto memberDto, String newMail) {
	// 새로운 이메일로 변경
		memberDto.setMemMail(newMail);
	}
	
	
	
	
	
	
}
