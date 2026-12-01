package com.office.diary;

import java.util.List;

import com.office.DatabaseInfo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DiaryService {
	
	final private DiaryDao diaryDao;
	
	public DiaryService(DiaryDao diaryDao) {
		this.diaryDao = diaryDao;
	}

	public int writeNewDiary(HttpServletRequest request, HttpServletResponse response) {
		
		String diaryWord = request.getParameter("diaryWord");
		
		HttpSession session = request.getSession();
		String signinedMemberId = String.valueOf(session.getAttribute("signinedId"));
		
		DiaryDto diaryDto = new DiaryDto(0, diaryWord, signinedMemberId, null, null);
		
		int result = diaryDao.insertNewDiary(diaryDto);
		
		return result;
	}

	public List<DiaryDto> getMyDiaries(HttpServletRequest request, HttpServletResponse response) {
		
		String signInedMemberId = String.valueOf(request.getSession().getAttribute("signinedId"));
		
		List<DiaryDto> myDiaries = diaryDao.selectDiariesByMemId(signInedMemberId);
		
		request.setAttribute("myDiaries", myDiaries);
		
		return myDiaries;
	}

}
