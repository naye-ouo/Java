package com.office.ex.member;

public class MemberService {

	private MemberDao memberDao;

	// 생성자 - 누군가가 나를 만들 때 이런 것들이 필요하다
	public MemberService(MemberDao memberDao) {
		this.memberDao = memberDao;
	}

	public void signup(MemberDto memberDto) {

		int result = memberDao.insertNewMember(memberDto);

		if (result > 0) {
			
			System.out.println("회원가입이 완료되었습니다.");
			
		} else {
			
			System.out.println("회원가입에 실패하였습니다.");
			
		}

	}

	public String signin(MemberDto memberDto) {

		MemberDto selectedMemberDto = memberDao.selctMemberByMemId(memberDto.getMemID());

		if (selectedMemberDto != null) {
			
			if (selectedMemberDto.getMemPw().equals(memberDto.getMemPw())) {
				
				System.out.println("로그인에 성공하셨습니다!");
				
				return selectedMemberDto.getMemID();
				
			} else {
				
				System.out.println("로그인에 실패하셨습니다.");
				
				return null;
				
			}

		} else {

			System.out.println("로그인에 실패하셨습니다.");

			return null;
			
		}

	}

}
