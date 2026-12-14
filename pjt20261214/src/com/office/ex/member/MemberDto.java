package com.office.ex.member;

public class MemberDto {

	private String memID;
	private String memPw;
	private String memMail;
	private String memPhone;
	
	// 생성자 (점층적 생성자 오버로딩)
	public MemberDto() {
		
	}

	// 회원가입 때 사용
	public MemberDto(String memID, String memPw, String memMail, String memPhone) {
		this.memID = memID;
		this.memPw = memPw;
		this.memMail = memMail;
		this.memPhone = memPhone;
	}
	
	// 로그인 할 때 사용
	public MemberDto(String memID, String memPw) {
		this.memID = memID;
		this.memPw = memPw;
	}

	
	//Getter&Setter
	public String getMemID() {
		return memID;
	}

	public void setMemID(String memID) {
		this.memID = memID;
	}

	public String getMemPw() {
		return memPw;
	}

	public void setMemPw(String memPw) {
		this.memPw = memPw;
	}

	public String getMemMail() {
		return memMail;
	}

	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}

	public String getMemPhone() {
		return memPhone;
	}

	public void setMemPhone(String memPhone) {
		this.memPhone = memPhone;
	}
	

}
