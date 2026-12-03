package com.office.allowanceTracker;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;


@WebServlet("*.ats")
public class AllowanceTrackerController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public AllowanceTrackerController() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		AllowanceTrackerService allowanceTrackerService = null;
		
		String nextPage = null;
		
		switch(command) {
		case "/allowanceTracker_home.ats":
			
			allowanceTrackerService = new AllowanceTrackerService(new AllowanceTrackerDao());
			List<AllowanceTrackerDto> homeDtos = allowanceTrackerService.getStatus(request, response);
			
			int balance = 0;
			if (homeDtos != null && !homeDtos.isEmpty()) {
				balance = homeDtos.get(0).getTotal();
			}
			request.setAttribute("balance", balance);
			
			nextPage = generateView("/allowanceTracker_home");
			
			break;
		
		case "/allowanceTracker_expense_form.ats":
			
			nextPage = generateView("/allowanceTracker_expense_form");
			
			break;
		
		case "/allowanceTracker_expense_confirm.ats":			
			
			allowanceTrackerService = new AllowanceTrackerService(new AllowanceTrackerDao());
			
			int resultForAddExpense = allowanceTrackerService.addExpense(request, response);
			
			request.setAttribute("resultForAddExpense", resultForAddExpense);
			
			nextPage = generateView("/allowanceTracker_expense_result");
			
			break;
			
		case "/allowanceTracker_income_form.ats":
			
			nextPage = generateView("/allowanceTracker_income_form");
			
			break;
			
		case "/allowanceTracker_income_confirm.ats":
			
			allowanceTrackerService = new AllowanceTrackerService(new AllowanceTrackerDao());
			
			int resultForAddIncome = allowanceTrackerService.addIncome(request, response);
			
			request.setAttribute("resultForAddIncome", resultForAddIncome);
			
			nextPage = generateView("/allowanceTracker_income_result");
			
			break;
			
		case "/allowanceTracker_status_form.ats":
			
			allowanceTrackerService = new AllowanceTrackerService(new AllowanceTrackerDao());
			String startDate = request.getParameter("startDate");
			String endDate = request.getParameter("endDate");
			String type = request.getParameter("type");
			if (type == null || type.trim().isEmpty()) {
				type = "all";
			}
			
			List<AllowanceTrackerDto> dtos;
			if ((startDate == null || startDate.trim().isEmpty())
					&& (endDate == null || endDate.trim().isEmpty())
					&& "all".equals(type)) {
				dtos = allowanceTrackerService.getStatus(request, response);
			} else {
				dtos = allowanceTrackerService.getStatus(request, response, startDate, endDate, type);
			}
			
			request.setAttribute("dtos", dtos);
			
			nextPage = generateView("/allowanceTracker_status_form");
			
			break;
			
		case "/allowanceTracker_status_modify.ats":
			
			allowanceTrackerService = new AllowanceTrackerService(new AllowanceTrackerDao());
			allowanceTrackerService.getStatusByAtNo(request, response);
			
			nextPage = generateView("/allowanceTracker_status_modify");
			
			break;
			
		case "/allowanceTracker_status_modify_confirm.ats":
			
			allowanceTrackerService = new AllowanceTrackerService(new AllowanceTrackerDao());
			
			int resultForModifyStatus = allowanceTrackerService.modifyStatus(request, response);
			
			request.setAttribute("resultForModifyStatus", resultForModifyStatus);
			
			nextPage = generateView("/allowanceTracker_status_modify_result");
			
			break;
			
		case "/allowanceTracker_status_delete.ats":
			
			allowanceTrackerService = new AllowanceTrackerService(new AllowanceTrackerDao());
			
			int resultForDeleteStatus = allowanceTrackerService.deleteStatus(request, response);
			
			request.setAttribute("resultForDeleteStatus", resultForDeleteStatus);
			
			nextPage = generateView("/allowanceTracker_status_delete_result");
			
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
		return "/view/allowanceTracker" + viewName + ".jsp";
	}

}