package com.office.allowanceTracker;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.office.DatabaseInfo;

public class AllowanceTrackerDao {
	
	public List<AllowanceTrackerDto> getAllowanceTrackerById(String id) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		List<AllowanceTrackerDto> dtos = new ArrayList<>();
		
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			String sql = "SELECT * FROM tbl_allowance_tracker WHERE mem_id = ? ORDER BY at_no ASC";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, id);
			
			rs = pstmt.executeQuery();
			
			int runningTotal = 0;
			
			while(rs.next()) {
				
				int at_no = rs.getInt("at_no");
				String mem_id = rs.getString("mem_id");
				int income = rs.getInt("income");
				int expense = rs.getInt("expense");
				String history = rs.getString("history");
				runningTotal += income - expense;
				int total = runningTotal;
				String reg_date = rs.getString("reg_date");
				
				AllowanceTrackerDto allowanceTrackerDto = new AllowanceTrackerDto(at_no, mem_id, income, expense, history, total, reg_date);
				
				dtos.add(allowanceTrackerDto);
				
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if(rs != null) rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
			}
		}
		
		java.util.Collections.reverse(dtos);
		
		return dtos;
		
	}
	
	
	public int insertExpense(AllowanceTrackerDto allowanceTrackerDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		int result = -1;
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			String sql = "INSERT INTO tbl_allowance_tracker (mem_id, income, expense, history) VALUES (?, ?, ?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, allowanceTrackerDto.getMem_id());
			pstmt.setInt(2, allowanceTrackerDto.getIncome());
			pstmt.setInt(3, allowanceTrackerDto.getExpense());
			pstmt.setString(4, allowanceTrackerDto.getHistory());
			
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
			}
		}
		
		return result;
		
	}
	
	
	public int insertIncome(AllowanceTrackerDto allowanceTrackerDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		int result = -1;
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			String sql = "INSERT INTO tbl_allowance_tracker (mem_id, income, history) VALUES (?, ?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, allowanceTrackerDto.getMem_id());
			pstmt.setInt(2, allowanceTrackerDto.getIncome());
			pstmt.setString(3, allowanceTrackerDto.getHistory());
			
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
			}
		}
		
		return result;
		
	}
	
	
	public int updateAllowanceTracker(AllowanceTrackerDto allowanceTrackerDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		int result = -1;
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			String sql = "UPDATE tbl_allowance_tracker SET income = ?, expense = ?, history = ? WHERE at_no = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, allowanceTrackerDto.getIncome());
			pstmt.setInt(2, allowanceTrackerDto.getExpense());
			pstmt.setString(3, allowanceTrackerDto.getHistory());
			pstmt.setInt(4, allowanceTrackerDto.getAt_no());
			
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
			}
		}
		
		return result;
		
	}
	
	
	public int deleteAllowanceTracker(int at_no) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		
		int result = -1;
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			String sql = "DELETE FROM tbl_allowance_tracker WHERE at_no = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, at_no);
			
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
			}
		}
		
		return result;
		
	}
	

}