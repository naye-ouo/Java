package com.office.ex.map;

import java.util.HashMap;
import java.util.Iterator;

public class MainClass {

	public static void main(String[] args) {
		
		//HashMap
		
		HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
		
		// 데이터 추가 방법
		hashMap.put("박찬호", 80);
		hashMap.put("박지성", 90);
		hashMap.put("박세리", 100);
		
		// 데이터 조회
		int score = hashMap.get("박찬호");
		System.out.println(score);
		
		score = hashMap.get("박세리");
		System.out.println(score);
		
		//score = hashMap.get("손흥민");
		//System.out.println(score); --> 에러
		
		// 전체 데이터 조회
		Iterator<String> iter = hashMap.keySet().iterator();		// => keyset 으로 불러옴 ("박찬호", "박지성", "박세리") iterator 로 하나씩 반복하면서 조회함
		
		while (iter.hasNext()) {
			String key = iter.next();	// "박찬호"
			int value = hashMap.get(key);
			
			System.out.println("key: " + key + ", value: " + value); // key: 박찬호, value: 80
			
		// 데이터 수정
		System.out.println(hashMap.get("박찬호")); // 80
		hashMap.put("박찬호", 100);
		
		// 데이터 삭제
		 hashMap.remove("박찬호");
		 // 다시 전체 데이터 조회 할 때 "박찬호" 의 데이터는 사라져있음
		
			
		}
	}
	
}
