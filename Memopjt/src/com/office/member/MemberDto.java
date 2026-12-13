package com.office.member;

public class MemberDto {
	
	// 인스턴스 변수
	private final String memId;
	private String memPw;
	private String memName;
	private String memMail;
	

	// 생성자
	public MemberDto(String memId, String memPw, String memName, String memMail) {
		this.memId = memId;
		this.memPw = memPw;
		this.memName = memName;
		this.memMail = memMail;
	}

	//-------- ID --------
	public String getMemId() {
		return memId;
	}
	
	//-------- PW --------
	public String getMemPw() {
		return memPw;
	}
	
	public void setMemPw(String memPw) {
		this.memPw = memPw;
	}
	
	//-------- Name --------
	public String getMemName() {
		return memName;
	}
	
	public void setMemName(String memName) {
		this.memName = memName;
	}
	
	
	//-------- Mail --------
	public String getMemMail() {
		return memMail;
	}
	
	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}
	
	
	
	
}
