package com.office.ex.memo;

public class MemoService {

	private MemoDao memoDao;

	public MemoService(MemoDao memoDao) {
		this.memoDao = memoDao;
	}

	public void write(MemoDto memoDto) {

		int result = memoDao.insertNewMemo(memoDto);

		if (result > 0) {

			System.out.println("메모 작성 성공하였습니다.");

		} else {

			System.out.println("메모 작성에 실패했습니다.");

		}

	}

}
