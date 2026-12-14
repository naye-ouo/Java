package com.office.ex.memo;

public class MemoDto {

	private String memo;
	private String memId;
	
	
	// 생성자
	public MemoDto() {
		
	}
	
	public MemoDto(String memo, String memId) {

		this.memo = memo;
		this.memId = memId;
		
	}

	
	// Getter&Setter
	public String getMemo() {
		return memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getMemId() {
		return memId;
	}

	public void setMemId(String memId) {
		this.memId = memId;
	}
	
}
