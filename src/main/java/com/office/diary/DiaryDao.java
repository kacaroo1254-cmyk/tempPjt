package com.office.diary;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.office.DatabaseInfo;

public class DiaryDao {
	
	public int insertNewDiary(DiaryDto diaryDto) {
		
		int result = 0;
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			String sql = "insert into tbl_diary(diary_word, mem_id) values(?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, diaryDto.getDiary_word());
			pstmt.setString(2, diaryDto.getMem_id());
			
			result = pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}finally {
			
			try {
				
				if(pstmt != null)pstmt.close();
				if(conn != null)conn.close();
				
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			
		}
		
		return result;
	}

	public List<DiaryDto> selectDiariesByMemId(String signInedMemberId) {
		
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<DiaryDto> diaryDtos = new ArrayList<DiaryDto>();
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			String sql = "select * from tbl_diary td "
					+ "join tbl_member tm "
					+ "on td.mem_id = tm.mem_id "
					+ "where td.mem_id = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, signInedMemberId);

			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				
				int diary_no = rs.getInt("diary_no");
				String diary_word = rs.getString("diary_word");
				String mem_id = rs.getString("mem_id");
				String diary_reg_date = rs.getString("diary_reg_date");
				String diary_mod_date = rs.getString("diary_mod_date");
				
				DiaryDto diaryDto = new DiaryDto(diary_no, diary_word, null, diary_reg_date, null);
				diaryDtos.add(diaryDto);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}finally {
			
			try {
				
				if(rs != null)rs.close();
				if(pstmt != null)pstmt.close();
				if(conn != null)conn.close();
				
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			
		}
		
		return diaryDtos;
	}
	

}
