package com.office.diary;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("*.dir")
public class DiaryController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public DiaryController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		DiaryService diaryService = null;
		String nextPage = null;
		
		switch (command) {
		
		case "/diary_service.dir":
			
			nextPage = generateView("diary_home");
			
			break;
		
		case "/diary_write_form.dir":
			
			nextPage = generateView("write_form");
			
			break;
			
		case "/write_confirm.dir":
			
			diaryService = new DiaryService(new DiaryDao());
			int resultForWrite = diaryService.writeNewDiary(request, response);
			
			if(resultForWrite > 0) {
				
				nextPage = generateView("write_ok");
				
			}else {
				nextPage = generateView("write_ng");
			}
			
			break;

		case "/diary_list.dir":
			
			diaryService = new DiaryService(new DiaryDao());
			List<DiaryDto> myDiaries = diaryService.getMyDiaries(request, response);
			
			request.setAttribute("myDiaries", myDiaries);
			
			nextPage = generateView("list");
			
			break;
			
		case "/diary_delete.dir":
			
			diaryService = new DiaryService(new DiaryDao());
			int resultForDelete = diaryService.delete(request, response);
			
			request.setAttribute("resultForDelete", resultForDelete);
			
			nextPage = generateView("delete_result");
			
			break;
			
		case "/diary_modify.dir":
			
			diaryService = new DiaryService(new DiaryDao());
			diaryService.selectDiaryDto(request, response);
			
			nextPage = generateView("modify_form");
			
			break;
			
		case "/diary_modify_confirm.dir":
			
			diaryService = new DiaryService(new DiaryDao());
			int resultForModify = diaryService.modify(request, response);
			
			request.setAttribute("resultForModify", resultForModify);
			
			nextPage = generateView("modify_result");
			
			break;
			
		case "/diary_search.dir":
			
			diaryService = new DiaryService(new DiaryDao());
			
			List<DiaryDto> myDiarySearch = diaryService.searchDiaries(request, response);
			
			request.setAttribute("myDiaries", myDiarySearch);
			
			nextPage = generateView("list");
			
			break;
		
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	private String generateView(String viewName) {
		
		return "/view/diary/" + viewName + ".jsp";
		 
	}
}
