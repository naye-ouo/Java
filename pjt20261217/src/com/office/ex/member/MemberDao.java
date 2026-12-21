package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDao {
	
	// 회원 추가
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

			// 2. app과 database 연결 - Connection (다리 건설)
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

				if (conn != null) // (변수명) canot be resolve -> finally 에서는 인스턴스 변수로 올리지 않으면 (변수명) 이 누군지 모름
					conn.close();

			} catch (Exception e2) {

				e2.printStackTrace();

			}

		}
		
		return result;

	}
	
	// 회원 조회
	public MemberDto selectMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		final String DRIVER = "com.mysql.cj.jdbc.Driver"; // 드라이버에게 위치를 알려줌
		final String URL = "jdbc:mysql://localhost:3306/db_ourmember"; // 사용할 DB의 위치를 알려줌
		// jdbc:mysql:// mysql 과 통신하기 위한 통신 규약
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList<MemberDto> memberDtos = new ArrayList<MemberDto>();
		

		try {

			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);

			// 2. app과 database 연결 - Connection (다리 건설)
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			// 3. 작업지시서 - Query
			String sql = "select * from tbl_member "
					   + "where memId = ? AND memPw = ?"; 

			// 4. 일꾼 구인 - PreparedStatement / 일꾼 종류는 C R U D 4종류
			// 일꾼은 4명이 항상 대기하고 있다가 작업지시서에 따라 그 일을 잘하는 일꾼만 남고 나머지는 사라짐
			pstmt = conn.prepareStatement(sql);

			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());

			// 6. 일꾼한테 업무 지시하기 
			rs = pstmt.executeQuery(); 
			
			while (rs.next()) {
				
				MemberDto dto = new MemberDto();
				
				int memNo = rs.getInt("memNo");						// 2
				String memId = rs.getString("memId");				// gildong
				String memPw = rs.getString("memPw");				// 1234
				String memMail = rs.getString("memMail");			// gildong@gmail.com
				String memRegDate = rs.getString("memRegDate");		// 2026-12-21 09:19:38
				
				dto.setMemNo(memNo);
				dto.setMemId(memId);
				dto.setMemPw(memPw);
				dto.setMemMail(memMail);
				dto.setMemRegDate(memRegDate);
				
				memberDtos.add(dto);
				
			}
		
			if(memberDtos.size() > 0) {
				
				System.out.println("SELECT SUCCESE!!");
				
			} else {
				
				System.out.println("SELECT FAIL!!");
				
				}
			

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			// 7. 외부 자원 해제
			try {

				// 8. 외부 자원 객체가 null 인지 아닌지 판단한다
				// 9. 외부 자원 객체 해제 순서 정하기
				// (변수명) canot be resolve -> finally 에서는 인스턴스 변수로 올리지 않으면 (변수명) 이 누군지 모름

				if (rs != null)
					rs.close(); 
				
				if (pstmt != null)
					pstmt.close(); // 일꾼 폭파

				if (conn != null)
					conn.close(); // 다리폭파

			} catch (Exception e2) {

				e2.printStackTrace();

			}

		}
		
		return memberDtos.size() > 0 ? memberDtos.get(0) : null;
		
	}

	// 회원 정보 수정
	public int updateBymemId(MemberDto memberDto) {
		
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

			// 2. app과 database 연결 - Connection (다리 건설)
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			// 3. 작업지시서 - Query
			String sql = "update tbl_member "
					+ "set memPw = ?, memMail = ? "
					+ "where memId = ?";

			// 4. 일꾼 구인 - PreparedStatement / 일꾼 종류는 C R U D 4종류
			// 일꾼은 4명이 항상 대기하고 있다가 작업지시서에 따라 그 일을 잘하는 일꾼만 남고 나머지는 사라짐
			pstmt = conn.prepareStatement(sql);

			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemPw());
			pstmt.setString(2, memberDto.getMemMail());
			pstmt.setString(3, memberDto.getMemId());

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

				if (conn != null) // (변수명) canot be resolve -> finally 에서는 인스턴스 변수로 올리지 않으면 (변수명) 이 누군지 모름
					conn.close();

			} catch (Exception e2) {

				e2.printStackTrace();

			}

		}
		
		return result;
		
	}

	
	// 회원 삭제
	public int deleteMemberByMemId(String memId) {
		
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

			// 2. app과 database 연결 - Connection (다리 건설)
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			// 3. 작업지시서 - Query
			String sql = "delete from tbl_member "
					   + "where memId = ?";

			// 4. 일꾼 구인 - PreparedStatement / 일꾼 종류는 C R U D 4종류
			// 일꾼은 4명이 항상 대기하고 있다가 작업지시서에 따라 그 일을 잘하는 일꾼만 남고 나머지는 사라짐
			pstmt = conn.prepareStatement(sql);

			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memId);
		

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

				if (conn != null) // (변수명) canot be resolve -> finally 에서는 인스턴스 변수로 올리지 않으면 (변수명) 이 누군지 모름
					conn.close();

			} catch (Exception e2) {

				e2.printStackTrace();

			}

		}
		
		return result;
		
	}

}
