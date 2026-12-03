<%@page import="com.office.diary.DiaryDto"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp"/>

<link href="./res/css/diary/diarylist.css" rel="stylesheet">

<jsp:include page="../include/diary/diary.jsp"/>
</head>
<body>

	<jsp:include page="../include/header.jsp"/>
	<jsp:include page="../include/nav.jsp"/>
	
	<section>
		<div class = "article_wrap">
		
		<h3>THIS PAGE IS MY DIARIES</h3>
		
		<form action="<%=request.getContextPath() %>/diary_search.dir"
							method="get"
							name="search_form">
		
        <textarea
                class="basic_input"
                name="diaryWord"
                placeholder="Input Word!!"></textarea>
                
		<input class="basic_input_button" type="button" value="검색" onclick = "searchDiary();">
		
		</form>
		<table border = "1">
			<thead>
				<tr>
					<th>diaryWord</th>
					<th>diaryRegDate</th>
					<th>MANAGE</th>
				</tr>
			</thead>
			<tbody>
				
				<c:forEach var="item" items="${myDiaries}">
					<tr>
						<td>${item.diary_word}</td>
						<td>${item.diary_reg_date}</td>
						<td>
							<a href="<%=request.getContextPath() %>/diary_modify.dir?diary_no=${item.diary_no}">수정</a>
							<form action="<%=request.getContextPath() %>/diary_delete.dir"
							method="POST"
							name="delete_form">
							<input type="hidden" name="diary_no" value="${item.diary_no}">
							<input type="button" value="DELETE" onclick="deleteForm(this);">
							</form>
						</td>
					</tr>
				</c:forEach>
			
			</tbody>
			
		</table>
		</div>
		
	
	</section>
	
	
<jsp:include page="../include/footer.jsp"/>

</body>
</html>