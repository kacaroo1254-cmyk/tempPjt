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

	    HttpSession session = request.getSession();
	    String signinedMemberId = String.valueOf(session.getAttribute("signinedId"));

	    TodolistDto todolistDto = new TodolistDto(signinedMemberId,todo_content);

	   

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

		    return myTodolist;
		}
		
	
	}


