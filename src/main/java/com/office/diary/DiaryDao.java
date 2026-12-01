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
			String sql = "insert into tbl_diary(diaryWord, memId) values(?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, diaryDto.getDiaryWord());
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
				int diaryNo = rs.getInt("diaryNo");
				String diaryWord = rs.getString("diaryWord");
				String mem_id = rs.getString("mem_id");
				String diaryRegDate = rs.getString("diaryRegDate");
				String diaryModDate = rs.getString("diaryModDate");
				int mem_no = rs.getInt("mem_no");
				String mem_pw = rs.getString("mem_pw");
				String mem_mail = rs.getString("mem_mail");
				String mem_phone = rs.getString("mem_phone");
				int mem_is = rs.getInt("mem_is");
				String mem_reg_date = rs.getString("mem_reg_date");
				String mem_mod_date = rs.getString("mem_mod_date");
				
				DiaryDto diaryDto = new DiaryDto();
				
				diaryDto.setDiaryNo(diaryNo);
				diaryDto.setDiaryWord(diaryWord);
				diaryDto.setDiaryRegDate(diaryRegDate);
				diaryDto.setDiaryModDate(diaryModDate);
				
				diaryDto.setMem_no(mem_no);
				diaryDto.setMem_id(mem_id);
				diaryDto.setMem_pw(mem_pw);
				diaryDto.setMem_is(mem_is);
				diaryDto.setMem_mail(mem_mail);
				diaryDto.setMem_phone(mem_phone);
				diaryDto.setDiaryRegDate(diaryRegDate);
				diaryDto.setDiaryModDate(diaryModDate);
				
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
