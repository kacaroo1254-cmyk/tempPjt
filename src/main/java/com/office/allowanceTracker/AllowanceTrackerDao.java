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
			
			String sql = "SELECT at_no, mem_id, income, expense, history, "
					+ "SUM(COALESCE(income, 0) - COALESCE(expense, 0)) "
					+ "OVER (PARTITION BY mem_id ORDER BY at_no ASC "
					+ "ROWS UNBOUNDED PRECEDING) AS total, "
					+ "DATE_FORMAT(reg_date, '%Y-%m-%d %H:%i') AS reg_date "
					+ "FROM tbl_allowance_tracker "
					+ "WHERE mem_id = ? "
					+ "ORDER BY at_no desc";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, id);
			
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				
				int at_no = rs.getInt("at_no");
				String mem_id = rs.getString("mem_id");
				int income = rs.getInt("income");
				int expense = rs.getInt("expense");
				String history = rs.getString("history");
				int total = rs.getInt("total");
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
		
		
		return dtos;
		
	}
	
	
	public List<AllowanceTrackerDto> getAllowanceTrackerById(String id, String startDate, String endDate, String type) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<AllowanceTrackerDto> dtos = new ArrayList<>();
		
		try {
			Class.forName(DatabaseInfo.DRIVER);
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			StringBuilder sql = new StringBuilder();
			sql.append("SELECT at_no, mem_id, income, expense, history, total, ")
			   .append("DATE_FORMAT(reg_date, '%Y-%m-%d %H:%i') AS reg_date ")
			   .append("FROM (")
			   .append("SELECT at_no, mem_id, income, expense, history, ")
			   .append("SUM(COALESCE(income, 0) - COALESCE(expense, 0)) ")
			   .append("OVER (PARTITION BY mem_id ORDER BY at_no ASC ROWS UNBOUNDED PRECEDING) AS total, reg_date ")
			   .append("FROM tbl_allowance_tracker WHERE mem_id = ?")
			   .append(") AS tracker WHERE 1 = 1 ");
			
			int parameterIndex = 2;
			if (startDate != null && !startDate.trim().isEmpty()) {
				sql.append("AND DATE(reg_date) >= ? ");
			}
			if (endDate != null && !endDate.trim().isEmpty()) {
				sql.append("AND DATE(reg_date) <= ? ");
			}
			if ("income".equals(type)) {
				sql.append("AND COALESCE(income, 0) > 0 ");
			} else if ("expense".equals(type)) {
				sql.append("AND COALESCE(expense, 0) > 0 ");
			}
			sql.append("ORDER BY at_no DESC");
			
			pstmt = conn.prepareStatement(sql.toString());
			pstmt.setString(1, id);
			if (startDate != null && !startDate.trim().isEmpty()) {
				pstmt.setString(parameterIndex++, startDate);
			}
			if (endDate != null && !endDate.trim().isEmpty()) {
				pstmt.setString(parameterIndex++, endDate);
			}
			
			rs = pstmt.executeQuery();
			while (rs.next()) {
				dtos.add(new AllowanceTrackerDto(
					rs.getInt("at_no"), rs.getString("mem_id"), rs.getInt("income"),
					rs.getInt("expense"), rs.getString("history"), rs.getInt("total"),
					rs.getString("reg_date")
				));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null) rs.close();
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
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