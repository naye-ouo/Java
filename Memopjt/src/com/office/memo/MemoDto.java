package com.office.memo;

import java.time.LocalDate;

public class MemoDto {

	// 인스턴스 변수
	private final LocalDate memoCreateDate;
	private LocalDate memoModifiedDate = null;
	private String memoTitle;
	private String memoDetail;
	
	
	//생성자
	public MemoDto(LocalDate memoCreateDate, String memoTitle, String memoDetail) {
		this.memoCreateDate = memoCreateDate;
		this.memoTitle = memoTitle;
		this.memoDetail = memoDetail;
	}

	
	//-------- memoModifiedDate --------
	public LocalDate getMemoModifiedDate() {
		return memoModifiedDate;
	}
	
	public void setMemoModifiedDate(LocalDate memoModifiedDate) {
		this.memoModifiedDate = memoModifiedDate;
	}

	//-------- memoTitle --------
	public String getMemoTitle() {
		return memoTitle;
	}
	
	public void setMemoTitle(String memoTitle) {
		this.memoTitle = memoTitle;
	}

	//-------- memoDetail --------
	public String getMemoDetail() {
		return memoDetail;
	}
	
	public void setMemoDetail(String memoDetail) {
		this.memoDetail = memoDetail;
	}

	//-------- memoCreateDate --------
	public LocalDate getMemoCreateDate() {
		return memoCreateDate;
	}
	
	
	
	
	
}
