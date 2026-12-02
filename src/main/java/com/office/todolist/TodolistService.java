package com.office.todolist;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class TodolistService {
	
	final private TodolistDao todolistDao;
	
	
	public TodolistService(TodolistDao todolistDao) {
		
		this.todolistDao = todolistDao;
	}
	
	public int writeNewTodolist(HttpServletRequest request, HttpServletResponse response) {

	    String todo_content = request.getParameter("todo_content");
	    String todo_expire_date = request.getParameter("todo_expire_date");

	    HttpSession session = request.getSession();
	    String signinedMemberId = String.valueOf(session.getAttribute("signinedId"));

	    TodolistDto todolistDto = new TodolistDto(signinedMemberId,todo_content, todo_expire_date);

	   

	    int result = todolistDao.insertTodolist(todolistDto);

	    return result;
	    
	}
	    
	public List<TodolistDto> getMyTodolist (HttpServletRequest request, HttpServletResponse response){
		
		 String signinedMemberId = String.valueOf(
		            request.getSession().getAttribute("signinedId"));

		    // 로그인한 회원의 할 일 목록 조회
		    List<TodolistDto> myTodolist =
		            todolistDao.selectTodolistByMemid(signinedMemberId);

		    // request에 데이터 저장
		    request.setAttribute("myTodolist", myTodolist);
		    request.setAttribute("today", java.time.LocalDate.now().toString());

		    return myTodolist;
		}
	
	public int updateTodolistComplete(HttpServletRequest request, HttpServletResponse response) {

	    int todo_no = Integer.parseInt(request.getParameter("todo_no"));

	    String signinedMemberId = String.valueOf(
	            request.getSession().getAttribute("signinedId"));

	    int result = todolistDao.updateTodolistComplete(todo_no, signinedMemberId);

	    return result;
	}
	
	public int deleteTodolist(HttpServletRequest request, HttpServletResponse response) {
		
		 int todo_no = Integer.parseInt(request.getParameter("todo_no"));

		 String signinedMemberId = String.valueOf(
		         request.getSession().getAttribute("signinedId"));

		 int result = todolistDao.deleteTodolist(todo_no, signinedMemberId);

		 return result;
		}
	
	public int updateTodolist(HttpServletRequest request, HttpServletResponse response) {
		
		int todo_no = Integer.parseInt(request.getParameter("todo_no"));
		
		String todo_content = request.getParameter("todo_content");
		String todo_expire_date = request.getParameter("todo_expire_date");

		String signinedMemberId = String.valueOf(
		        request.getSession().getAttribute("signinedId"));
		
		int result = todolistDao.updateTodolist(todo_no, signinedMemberId, todo_content, todo_expire_date);
		 
		 return result;
	
	}
	
	public TodolistDto getTodolistByTodoNo(HttpServletRequest request, HttpServletResponse response) {
		
		int todo_no = Integer.parseInt(request.getParameter("todo_no"));
		
		String signinedMemberId = String.valueOf(
		        request.getSession().getAttribute("signinedId"));
		
		TodolistDto todolistDto = todolistDao.selectTodolistByTodoNo(todo_no, signinedMemberId);
		
		return todolistDto;
		
	}

}
