package com.office.memo;

import java.util.ArrayList;
import java.util.HashMap;

public class MemoDao {

	private HashMap<String, ArrayList<MemoDto>> memoMap = new HashMap<>(); 
	
	//회원 메모리스트 생성
	public void createMemoList(String memId) {
		
		ArrayList<MemoDto> memoList = new ArrayList<>();
		memoMap.put(memId, memoList);
		
	}
	
	//회원 메모리스트 삭제
	public void deleteMemoList(String inputId) {
		
		memoMap.remove(inputId);
		
	}
	
	//메모 추가
	public void insertMemo(String memId, MemoDto memoDto) {
		
		ArrayList<MemoDto> memoList = memoMap.get(memId);
		memoList.add(memoDto);
		
	}
	
	//메모 조회
	public ArrayList<MemoDto> findMemoList(String memId) {
		
		ArrayList<MemoDto> memoList = memoMap.get(memId);
		return memoList;
		
	}
	
	//선택한 메모 조회
	public MemoDto findMemo(String memId, int index) {
		
		ArrayList<MemoDto> memoList = memoMap.get(memId);
		MemoDto memoDto = memoList.get(index);
		
		return memoDto;
	}
	
	//선택한 메모 삭제
	public void deleteMemo(String memId, int index) {
		
		ArrayList<MemoDto> memoList = memoMap.get(memId);
		memoList.remove(index);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
