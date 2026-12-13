package com.office.memo;

import java.util.ArrayList;
import java.util.Scanner;

public class MemoController {

	private Scanner scanner;
	private MemoService memoService;

	// 생성자
	public MemoController(Scanner scanner, MemoService memoService) {
		this.scanner = scanner;
		this.memoService = memoService;
	}

	// 메모작성
	public void writeMemo(String memId) {

		scanner.nextLine(); // 남아있는 Enter 제거
		// nextLine 은 클래스에서 엔터를 만날 때까지 한 줄 전체를
		// 문자열로 읽어오는 메서드

		System.out.println("메모 제목을 입력해주세요.");
		String memoTitle = scanner.nextLine();

		System.out.println("메모 내용을 입력해주세요.");
		String memoDetail = scanner.nextLine();

		memoService.writeMemo(memId, memoTitle, memoDetail);

		System.out.println("메모 작성이 완료되었습니다!");
	}

	// 메모 조회
	public void readMemo(String memId) {
		ArrayList<MemoDto> memoList = memoService.findMemoList(memId);

		if (memoList.size() == 0) {
			System.out.println("작성된 메모가 없습니다.");

		} else {

			System.out.println("===============나의 메모 목록===============");
			System.out.println();

			for (int i = 0; i < memoList.size(); i++) {

				MemoDto memoDto = memoList.get(i);

				System.out.println("[" + (i + 1) + "번 메모]");
				System.out.println("제목 : " + memoDto.getMemoTitle());
				System.out.println("내용 : " + memoDto.getMemoDetail());
				System.out.println("작성일 : " + memoDto.getMemoCreateDate());

				if (memoDto.getMemoModifiedDate() == null) {
					System.out.println("수정일 : 수정 기록 없음");
				} else {
					System.out.println("수정일 : " + memoDto.getMemoModifiedDate());
				}
				System.out.println();

			}

			System.out.println("============================================");

		}
	}

	// 메모 수정
	public void modifyMemo(String memId) {

		ArrayList<MemoDto> memoList = memoService.findMemoList(memId);

		if (memoList.size() == 0) {
			System.out.println("수정할 메모가 없습니다.");
		} else {
			readMemo(memId);
			System.out.println("수정할 메모 번호를 입력해주세요.");
			int modifyNum = scanner.nextInt();

			if (modifyNum < 1 || modifyNum > memoList.size()) {
				System.out.println("존재하지 않는 메모 번호입니다.");
			} else {
				MemoDto memoDto = memoService.findMemo(memId, modifyNum - 1);
				
				System.out.println("===============메모 수정===============");
				System.out.println();
				System.out.println("0. 돌아가기");
				System.out.println("1. 제목 수정");
				System.out.println("2. 내용 수정");
				System.out.println();
				System.out.println("=======================================");
				System.out.println("메뉴 선택: ");
				
				int selectedMenuNumber = scanner.nextInt();
				
				switch (selectedMenuNumber) {
				case 0:
					
					break;

				case 1: // 제목 수정
					
					scanner.nextLine(); // 잔여 Enter 제거
					System.out.println("새로운 제목을 입력해주세요.");
					String newTitle = scanner.nextLine();
					
					memoService.modifyMemoTitle(memoDto, newTitle);
					System.out.println("제목 변경이 완료되었습니다.");
					
					break;
					
				case 2: // 내용 수정
					
					scanner.nextLine(); // 잔여 Enter 제거
					System.out.println("새로운 내용을 입력해주세요.");
					String newDetail = scanner.nextLine();
					
					memoService.modifyMemoDetail(memoDto, newDetail);
					System.out.println("내용 변경이 완료되었습니다.");
					
					break;
		
				}
			}
		}

	}
	
	// 메모 삭제
	public void deleteMemo(String memId) {
		
		ArrayList<MemoDto> memoList = memoService.findMemoList(memId);
		
		if (memoList.size() == 0) {
			System.out.println("삭제할 메모가 없습니다.");
		} else {
			readMemo(memId);
			System.out.println("삭제할 메모 번호를 입력해주세요.");
			int deleteNum = scanner.nextInt();

			if (deleteNum < 1 || deleteNum > memoList.size()) {
				System.out.println("존재하지 않는 메모 번호입니다.");
			} else {
				memoService.deleteMemo(memId, deleteNum - 1);
				System.out.println("메모 삭제가 완료되었습니다.");
				}
			}
		
	}

}
