package com.office.center;

import java.util.ArrayList;
import java.util.Iterator;

public class CenterDB {
	
	private ArrayList<Member> members = new ArrayList<Member>();
	
	// 신규 회원 가입 메서드
	public void addNewMember(Member member) {
		this.members.add(member);
		
		for (int i = 0; i < members.size(); i++) {
			System.out.println(members.get(i).getMemId());
			System.out.println(members.get(i).getMemPw());
			System.out.println(members.get(i).getMemMail());
			System.out.println(members.get(i).getMemPhone());
		}
	}
	
	// 회원 정보 조회 메서드
	public void searchMember(Member member) {
		
		for (int i = 0; i < members.size(); i++) {
			
			if(
			members.get(i).getMemId().equals(member.getMemId())
			&&
			members.get(i).getMemPw().equals(member.getMemPw())
			) {
				System.out.println("회원 정보가 존재합니다.");
				
				System.out.println(members.get(i).getMemMail());
				System.out.println(members.get(i).getMemPhone());
			} else {
				System.out.println("회원 정보를 확인할 수 없습니다.");
			}
		}
	}
	
	
	/*
	public static void main(String[] args) {
		
		// 회원들의 정보를 ArrayList 를 사용하여 관리
		
		//ArrayList<E> E 부분에 데이터 타입을 명시
		
		ArrayList<String> list = new ArrayList<String>();
		//  추가
		list.add("hello");
		list.add("good");
		// ["hello", "good"] 이런 형태로 들어가있음
		list.add("morning");
		// ["hello", "good", "morning"] 추가하면 추가하는 대로 들어감
		list.add("afternoon");
		
		
		// 조회
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		// 삭제
		list.remove(1);
		// ["hello", "morning", "afternoon"]
		
		list.remove(2);
		// ["hello", "morning"]
		
	}
	*/
	
}
