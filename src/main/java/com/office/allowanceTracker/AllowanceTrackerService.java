package com.office.allowanceTracker;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AllowanceTrackerService {
	
	final private AllowanceTrackerDao allowanceTrackerDao;
	
	public AllowanceTrackerService(AllowanceTrackerDao allowanceTrackerDao) {
		this.allowanceTrackerDao = allowanceTrackerDao;
	}
	
	
	public int addExpense (HttpServletRequest request, HttpServletResponse response) {
		
		String mem_id = (String) request.getSession().getAttribute("signinedId");
		
		int expense = Integer.parseInt(request.getParameter("expense"));
		String history = request.getParameter("history");
		
		AllowanceTrackerDto allowanceTrackerDto = new AllowanceTrackerDto(mem_id, 0, expense, history);
		
		int result = allowanceTrackerDao.insertExpense(allowanceTrackerDto);
		
		return result;
	}


	public int addIncome(HttpServletRequest request, HttpServletResponse response) {
		
		String mem_id = (String) request.getSession().getAttribute("signinedId");

		int income = Integer.parseInt(request.getParameter("income"));
		String history = request.getParameter("history");
		
		AllowanceTrackerDto allowanceTrackerDto = new AllowanceTrackerDto(mem_id, income, 0, history);
		
		int result = allowanceTrackerDao.insertIncome(allowanceTrackerDto);
		
		return result;
	}


	public List<AllowanceTrackerDto> getStatus(HttpServletRequest request, HttpServletResponse response) {
		
		String mem_id = (String) request.getSession().getAttribute("signinedId");
		
		return allowanceTrackerDao.getAllowanceTrackerById(mem_id);
		
	}
	
	public List<AllowanceTrackerDto> getStatus(HttpServletRequest request, HttpServletResponse response,
			String startDate, String endDate, String type) {
		
		String mem_id = (String) request.getSession().getAttribute("signinedId");
		
		return allowanceTrackerDao.getAllowanceTrackerById(mem_id, startDate, endDate, type);
	}

	
	public int modifyStatus(HttpServletRequest request, HttpServletResponse response) {
		
		int at_no = Integer.parseInt(request.getParameter("at_no"));
		int income = Integer.parseInt(request.getParameter("income"));
		int expense = Integer.parseInt(request.getParameter("expense"));
		String history = request.getParameter("history");
		
		AllowanceTrackerDto allowanceTrackerDto = new AllowanceTrackerDto(at_no, null, income, expense, history, 0, null);
		
		int result = allowanceTrackerDao.updateAllowanceTracker(allowanceTrackerDto);
		
		return result;

	}


	public void getStatusByAtNo(HttpServletRequest request, HttpServletResponse response) {

		String mem_id = (String) request.getSession().getAttribute("signinedId");
		
		List<AllowanceTrackerDto> dtos = allowanceTrackerDao.getAllowanceTrackerById(mem_id);
		
		int at_no = Integer.parseInt(request.getParameter("at_no"));
		
		for (AllowanceTrackerDto dto : dtos) {
		    if (dto.getAt_no() == at_no) {
		        request.setAttribute("dto", dto);
		        break;
		    }
		}
	}
	
	
	public int deleteStatus(HttpServletRequest request, HttpServletResponse response) {
		
		int at_no = Integer.parseInt(request.getParameter("at_no"));
		
		return allowanceTrackerDao.deleteAllowanceTracker(at_no);

	}
	
}