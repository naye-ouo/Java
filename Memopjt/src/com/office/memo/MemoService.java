package com.office.memo;

import java.time.LocalDate;
import java.util.ArrayList;

public class MemoService {

	private MemoDao memoDao = new MemoDao();
	
	// 메모리스트 생성 요청
	public void createMemoList(String memId) {
		memoDao.createMemoList(memId);
	}
	
	// 메모리스트 삭제 요청
	public void deleteMemoList(String memId) {
		memoDao.deleteMemoList(memId);
	}
	
	// 메모작성
	public void writeMemo(String memId, String memoTitle, String memoDetail) {
		
		LocalDate memoCreateDate = LocalDate.now();
		MemoDto memoDto = new MemoDto(memoCreateDate, memoTitle, memoDetail);
		memoDao.insertMemo(memId, memoDto);
		
	}
	
	// 전체 메모 목록 조회
	public ArrayList<MemoDto> findMemoList(String memId) {
		
		ArrayList<MemoDto> memoList = memoDao.findMemoList(memId);
		return memoList;
		
	}
	
	// 선택 메모 조회
	public MemoDto findMemo(String memId, int index) {
		
		MemoDto memoDto = memoDao.findMemo(memId, index);
		
		return memoDto;
	}
	
	// 선택 메모 제목 수정
	public void modifyMemoTitle(MemoDto memoDto, String newTitle) {
		
		memoDto.setMemoTitle(newTitle);
		memoDto.setMemoModifiedDate(LocalDate.now());
		
	}
	
	// 선택 메모 내용 수정
	public void modifyMemoDetail(MemoDto memoDto, String newDetail) {
		
		memoDto.setMemoDetail(newDetail);
		memoDto.setMemoModifiedDate(LocalDate.now());
		
	}
	
	// 선택 메모 삭제 요청
	public void deleteMemo(String memId, int index) {
		
		memoDao.deleteMemo(memId, index);
		
	}
	
	
}
