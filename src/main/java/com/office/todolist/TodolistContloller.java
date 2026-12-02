package com.office.todolist;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@WebServlet("*.tdl")
public class TodolistContloller extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public TodolistContloller() {
        super();
       
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		TodolistService todolistService = null;
		String nextPage = null;
		
		switch (command) {
		case "/todolist.tdl": 
			
			nextPage = generateView("todolist_home");
			
			break;
			
		case "/todolist_write_form.tdl":
		    nextPage = generateView("write_form");
		    break;
			
		case "/write_confirm.tdl":

	        todolistService = new TodolistService(new TodolistDao());

	        int resultForWrite =
	                todolistService.writeNewTodolist(request, response);

	        if (resultForWrite > 0) {
	            nextPage = generateView("write_ok");
	            
	        } else {
	            nextPage = generateView("write_ng");
	        }

	        break;
	        
		case "/todolist_list.tdl":
			
			todolistService = new TodolistService(new TodolistDao());
			
			List<TodolistDto>myTodolistDtos = todolistService.getMyTodolist(request, response);
			
			nextPage = generateView("list");
			
			break;
			
		case "/todolist_complete.tdl":
			
			todolistService = new TodolistService(new TodolistDao());
			
			int resultForComplete = todolistService.updateTodolistComplete(request, response);
			
			if (resultForComplete > 0) {
		        nextPage = generateView("list");
		        todolistService.getMyTodolist(request, response);
		    } else {
		        nextPage = generateView("list");
		        todolistService.getMyTodolist(request, response);
		    }
			
			break;
			
		case "/todolist_delete.tdl":
			
			todolistService = new TodolistService(new TodolistDao());
			
			int resultFordelete = todolistService.deleteTodolist(request, response);
			
			if (resultFordelete > 0) {
		        nextPage = generateView("list");
		        todolistService.getMyTodolist(request, response);
		    } else {
		        nextPage = generateView("list");
		        todolistService.getMyTodolist(request, response);
		    }
			
			break;
			
		case "/todolist_update.tdl":
			
			todolistService = new TodolistService(new TodolistDao());
			
			int resultForupdate = todolistService.updateTodolist(request, response);
			
			if (resultForupdate > 0) {
		        nextPage = generateView("list");
		        todolistService.getMyTodolist(request, response);
		    } else {
		        nextPage = generateView("list");
		        todolistService.getMyTodolist(request, response);
		    }
			
			break;
			
		case "/todolist_update_form.tdl":
			
			todolistService = new TodolistService(new TodolistDao());
			
			TodolistDto todolistDto = todolistService.getTodolistByTodoNo(request, response);
			
			request.setAttribute("todolistDto", todolistDto);
			
			nextPage = generateView("update_form");
			
			break;
	        
	        
	    
	        
	     
		}
			
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
	}
		
		
		
		
		
		
	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
		
	}
	
	private String generateView(String viewName) {
		return "/view/todolist/" + viewName + ".jsp";
	}

}
