package com.office.todolist;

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
	    String signinedMemberId = String.valueOf(session.getAttribute("signinedMemberId"));

	    TodolistDto todolistDto = new TodolistDto(signinedMemberId,todo_content);

	   

	    int result = todolistDao.insertTodolist(todolistDto);

	    return result;
	}

}
