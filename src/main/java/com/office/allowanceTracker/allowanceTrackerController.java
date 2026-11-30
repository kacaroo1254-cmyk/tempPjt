package com.office.allowanceTracker;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/allowanceTrackerController")
public class allowanceTrackerController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public allowanceTrackerController() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		allowanceTrackerService allowanceTrackerService = null;
		
		String nextPage = null;
		
		switch(command) {
		case "/allowanceTracker_form.at":
			
			nextPage = generateView("/allowanceTracker_form");
			
			break;
		}
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}
	
	
	private String generateView(String viewName) {
		return "/view/allowanceTracker" + viewName + ".jsp";
	}

}
