package com.office.todolist;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.office.DatabaseInfo;

public class TodolistDao {
	
	
	
	
	public int insertTodolist(TodolistDto todolistDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = -1;
		
		
		try {
			
			Class.forName(DatabaseInfo.DRIVER);
			
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			String sql = "insert into tbl_todolist "
			        + "(mem_id, todo_content) "
			        + "values (?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, todolistDto.getMem_id());
			pstmt.setString(2, todolistDto.getTodo_content());

			
			result = pstmt.executeUpdate();
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		
		return result;
		
	
	}


}
