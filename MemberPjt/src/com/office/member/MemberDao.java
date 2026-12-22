package com.office.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDao {


	
	// 회원 추가
	public int insertNewMember(MemberDto memberDto) {

		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/db_memomember";
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {

			Class.forName(DRIVER);

			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "insert into tbl_member(memId, memPw, memName, memMail) " + "value(?, ?, ?, ?)";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemName());
			pstmt.setString(4, memberDto.getMemMail());

			result = pstmt.executeUpdate(); // 0 : 실패 / 1 : 성공

			if (result <= 0) {
				System.out.println("FAIL");
			} else {
				System.out.println("SUCCESS");
			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {

				if (pstmt != null)
					pstmt.close();

				if (conn != null)
					conn.close();

			} catch (Exception e2) {

				e2.printStackTrace();

			}

		}

		return result;

	}

	// 회원 로그인
	public MemberDto login(String inputId, String inputPw) {

		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/db_memomember";
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList<MemberDto> memberDtos = new ArrayList<MemberDto>();

		try {

			Class.forName(DRIVER);

			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "select * from tbl_member " + "where memId = ? AND memPw = ?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, inputId);
			pstmt.setString(2, inputPw);

			rs = pstmt.executeQuery();

			MemberDto selectedMemberDto = null;
			
			if (rs.next()) {

			    String memId = rs.getString("memId");
			    String memPw = rs.getString("memPw");
			    String memName = rs.getString("memName");
			    String memMail = rs.getString("memMail");

			    selectedMemberDto = new MemberDto(memId, memPw, memName, memMail);

			    memberDtos.add(selectedMemberDto);
			}

			if (memberDtos.size() > 0) {

				System.out.println("SELECT SUCCESE!!");

			} else {

				System.out.println("SELECT FAIL!!");

			}

		} catch (Exception e) {

			e.printStackTrace();

		} finally {

			try {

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

}
