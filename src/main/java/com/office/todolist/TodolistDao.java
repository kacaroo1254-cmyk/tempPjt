package com.office.todolist;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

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
			        + "(mem_id, todo_content, todo_expire_date) "
			        + "values (?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, todolistDto.getMem_id());
			pstmt.setString(2, todolistDto.getTodo_content());
			pstmt.setString(3, todolistDto.getTodo_expire_date());

			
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
	public List<TodolistDto> selectTodolistByMemid(String signinedId) {
		
		System.out.println("signinedId : " + signinedId);
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<TodolistDto> todolistDtos =  new ArrayList<TodolistDto>();
		
		try {
			//1. 드라이버 로드 in 메모리
			Class.forName(DatabaseInfo.DRIVER);
			
			
			// 2. 다리건설 : Connection 생성 by 인증(Authentication)
			conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
			
			//3. SQL 작성 (작업지시서) 쿼리?
			String sql =  "select * from tbl_todolist td "
			           + "join tbl_member tm "
			           + "on td.mem_id = tm.mem_id "
			           + "where td.mem_id = ?";
			
			// 4. 일꾼 선택(생성) 일꾼 은 crud 중 하나
			pstmt = conn.prepareStatement(sql);
			
			//5. 데이터주입
			pstmt.setString(1, signinedId);

			
			//6. 작업지시
			rs = pstmt.executeQuery();
			
			/*
			 * executeQuery(): select, 반환형(ResulSet) -> while문으로 사용하자
			 * executeupdate():insert, update, delete , 무조건 int로 반환 반환형(int) -> 영향을 받는 행의수
			 */
			
				
			while (rs.next()) {
				int todo_no = rs.getInt("todo_no");
	            String mem_id = rs.getString("mem_id");
	            String todo_content = rs.getString("todo_content");
	            int todo_complete = rs.getInt("todo_complete");
	            String todo_RegDate = rs.getString("todo_RegDate");
	            String todo_expire_date = rs.getString("todo_expire_date");

	            TodolistDto todolistDto = new TodolistDto();

	            todolistDto.setTodo_no(todo_no);
	            todolistDto.setMem_id(mem_id);
	            todolistDto.setTodo_content(todo_content);
	            todolistDto.setTodo_complete(todo_complete);
	            todolistDto.setTodo_RegDate(todo_RegDate);
	            todolistDto.setTodo_expire_date(todo_expire_date);

	            todolistDtos.add(todolistDto);
		        }
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			//8. 외부자원해제
			try {
				if(rs != null) rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null)conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			
			
			
		}
		
		
		
		return todolistDtos;
		
		
	}
	

	public int updateTodolistComplete(int todo_no, String mem_id) {
	
	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    int result = -1;
	
	    try {
	        Class.forName(DatabaseInfo.DRIVER);
	
	        conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
	
	        String sql = "update tbl_todolist "
	                   + "set todo_complete = 1 - todo_complete "
	                   + "where todo_no = ? and mem_id = ?";
	
	        pstmt = conn.prepareStatement(sql);
	
	        pstmt.setInt(1, todo_no);
	        pstmt.setString(2, mem_id);
	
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
	
	public int deleteTodolist(int todo_no, String mem_id) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    int result = -1;

	    try {
	        Class.forName(DatabaseInfo.DRIVER);

	        conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);;

	        String sql = "delete from tbl_todolist "
	                   + "where todo_no = ? and mem_id = ?";

	        pstmt = conn.prepareStatement(sql);

	        pstmt.setInt(1, todo_no);
	        pstmt.setString(2, mem_id);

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
	
	public int updateTodolist(int todo_no, String mem_id, String todo_content, String todo_expire_date) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    int result = -1;

	    try {
	        Class.forName(DatabaseInfo.DRIVER);

	        conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);

	        String sql = "update tbl_todolist "
	                   + "set todo_content = ?, todo_expire_date = ? "
	                   + "where todo_no = ? and mem_id = ?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setString(1, todo_content);
	        pstmt.setString(2, todo_expire_date);
	        pstmt.setInt(3, todo_no);
	        pstmt.setString(4, mem_id);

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
	
	public TodolistDto selectTodolistByTodoNo(int todo_no, String mem_id) {

	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    TodolistDto todolistDto = null;

	    try {
	        Class.forName(DatabaseInfo.DRIVER);
	        conn = DriverManager.getConnection(DatabaseInfo.URL, DatabaseInfo.USER, DatabaseInfo.PASSWORD);
	        

	        String sql = "select * from tbl_todolist "
	                   + "where todo_no = ? and mem_id = ?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setInt(1, todo_no);
	        pstmt.setString(2, mem_id);

	        rs = pstmt.executeQuery();

	        if (rs.next()) {

	            todolistDto = new TodolistDto();

	            todolistDto.setTodo_no(rs.getInt("todo_no"));
	            todolistDto.setMem_id(rs.getString("mem_id"));
	            todolistDto.setTodo_content(rs.getString("todo_content"));
	            todolistDto.setTodo_complete(rs.getInt("todo_complete"));
	            todolistDto.setTodo_RegDate(rs.getString("todo_RegDate"));
	            todolistDto.setTodo_expire_date(rs.getString("todo_expire_date"));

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

	    return todolistDto;
	}
	

}
