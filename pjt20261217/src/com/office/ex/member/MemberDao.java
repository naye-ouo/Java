package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class MemberDao {

	public int insertNewMember(MemberDto memberDto) {

		final String DRIVER = "com.mysql.cj.jdbc.Driver"; // 드라이버에게 위치를 알려줌
		final String URL = "jdbc:mysql://localhost:3306/db_ourmember"; // 사용할 DB의 위치를 알려줌
		// jdbc:mysql:// mysql 과 통신하기 위한 통신 규약
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {

			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);

			// 2. app과 database 연결 - Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			// 3. 작업지시서 - Query
			String sql = "insert into tbl_member(memId, memPw, memMail) " + "value(?, ?, ?)"; // 스트레이트

			// 4. 일꾼 구인 - PreparedStatement / 일꾼 종류는 C R U D 4종류
			// 일꾼은 4명이 항상 대기하고 있다가 작업지시서에 따라 그 일을 잘하는 일꾼만 남고 나머지는 사라짐
			pstmt = conn.prepareStatement(sql);

			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());

			// 6. 일꾼한테 업무 지시하기 / int 를 반환 하는데 -> 쿼리문이 영향을 끼친 행의 갯수
			result = pstmt.executeUpdate(); // 0 : 실패 / 1 : 성공

			if (result <= 0) {
				System.out.println("FAIl");
			} else {
				System.out.println("SUCCESS");
			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			// 7. 외부 자원 해제
			try {

				// 8. 외부 자원 객체가 null 인지 아닌지 판단한다
				// 9. 외부 자원 객체 해제 순서 정하기

				if (pstmt != null)
					pstmt.close();

				if (conn != null) // ~ canot be resolve -> finally 에서는 인스턴스 변수로 올리지 않으면 ~ 이 누군지 모름
					conn.close();

			} catch (Exception e2) {

				e2.printStackTrace();

			}

		}
		
		return result;

	}

}
