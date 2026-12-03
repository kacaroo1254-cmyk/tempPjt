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

	public int delete(HttpServletRequest request, HttpServletResponse response) {
		
		int diary_no = Integer.parseInt(request.getParameter("diary_no"));
		int result = diaryDao.delete(diary_no);
		
		if (result > 0) {
			
			System.out.println("[DiaryService] DELETE SUCCESS");
			
		} else {
			
			System.out.println("[DiaryService] DELETE FAIL");
		}
		return result;
	}
	

	public void selectDiaryDto(HttpServletRequest request, HttpServletResponse response) {
		int diary_no = Integer.parseInt(request.getParameter("diary_no"));
		
		DiaryDto selectedDiaryDto = diaryDao.selectDiaryDtoByDiaryNo(diary_no);
		
		request.setAttribute("selectedDiaryDto", selectedDiaryDto);
	}

	public int modify(HttpServletRequest request, HttpServletResponse response) {
		int diary_no = Integer.parseInt(request.getParameter("diary_no"));
		
		String diary_Word = request.getParameter("diaryWord");
		DiaryDto diaryDto = new DiaryDto(0, diary_Word, null, null, null);
		
		diaryDto.setDiary_no(diary_no);
		int result = diaryDao.update(diaryDto);
		
		if (result > 0) {
			System.out.println("[DiaryService] MODIFY SUCCESS");
			
		} else {
			System.out.println("[DiaryService] MODIFY FAIL");
			
		}
		return result;
	}

	public List<DiaryDto> searchDiaries(HttpServletRequest request, HttpServletResponse response) {
		
		String diary_Word = request.getParameter("diaryWord");
		
		HttpSession session = request.getSession();
		String signinedMemberId = String.valueOf(session.getAttribute("signinedId"));
		
		List<DiaryDto> myDiaries = diaryDao.searchDiariesByMemId(signinedMemberId, diary_Word);
		
		
		return myDiaries;
	}

}
