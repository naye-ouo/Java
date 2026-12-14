package com.office.ex.memo;

import java.util.ArrayList;
import java.util.HashMap;

public class MemoDao {
	
	HashMap<String, ArrayList<String>> memoDB = new HashMap<>();
	
	public int insertNewMemo(MemoDto memoDto) {
		
		// 메모 작성
		ArrayList<String> memos = memoDB.get(memoDto.getMemId()); //null or !null
		
		int myMemosSize1 = 0;
		
		if (memos == null) {
			// 메모 첫 작성일 시 ArrayList 생성
			memoDB.put(memoDto.getMemId(), new ArrayList<String>());
			myMemosSize1 = 0;
			
		} else {
			
			myMemosSize1 = memoDB.get(memoDto.getMemId()).size(); // 내 메모리스트의 사이즈
			
		}
		
		memos.add(memoDto.getMemo());
		
		int myMemosSize2 = memos.size();
		
		return myMemosSize2 > myMemosSize1 ? 1 : 0;
		
	}

	
	
}
