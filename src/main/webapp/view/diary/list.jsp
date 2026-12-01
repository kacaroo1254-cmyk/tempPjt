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

<jsp:include page="../include/diary/diary.jsp"/>
</head>
<body>

	<jsp:include page="../include/header.jsp"/>
	<jsp:include page="../include/nav.jsp"/>
	
	<article>
		<div class = "article_wrap">
		
		<h3>THIS PAGE IS MY DIARIES</h3>
		
		<table border = "1">
			<thead>
				<tr>
					<th>diaryWord</th>
					<th>diaryRegDate</th>
				</tr>
			</thead>
			<tbody>
				
				<c:forEach var="item" items="${myDiaries}">
					<tr>
						<td>${item.diaryWord}</td>
						<td>${item.diaryRegDate}</td>
					</tr>
				</c:forEach>
			
			</tbody>
			
		</table>
		</div>
		
	
	</article>
	
	
	<jsp:include page="../include/footer.jsp"/>

</body>
</html>