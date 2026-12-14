package com.office.ex.memo;

import java.util.Scanner;

import com.office.ex.CurrentSignlnedID;

public class MemoController {

	private Scanner scanner;
	private MemoService memoService;
	private CurrentSignlnedID currentSignlnedID;

	public MemoController(Scanner scanner, MemoService memoService, CurrentSignlnedID currentSignlnedID) {

		this.scanner = scanner;
		this.memoService = memoService;
		this.currentSignlnedID = currentSignlnedID;

	}

	public void execute() {

		boolean memoServiceFlag = true;

		while (memoServiceFlag) {

			System.out.println("1. 메모작성    2. 메모조회    3. 메모수정    4. 메모삭제    99.돌아가기");

			int selectedMenuNum = scanner.nextInt();

			String memo;
			
			switch (selectedMenuNum) {
			
			case 1: // 메모 작성

				System.out.println("새로운 메모를 입력하세요");
				memo = scanner.nextLine();
				
				memoService.write(new MemoDto(memo, currentSignlnedID.getSignInedMemberId()));
				
				break;
				
			case 2: // 메모 조회

				// 직접해보기
				
				break;
				
			case 3: // 메모 수정
				
				// 직접해보기
				
				break;
				
			case 4: // 메모 삭제

				// 직접해보기
				
				break;
				
			case 99: // 돌아가기

				
				
				break;

			}
		}

	}

}
