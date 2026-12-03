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
	
	<section>
		<div class = "section_wrap">
		
		<h3>DELETE FORM</h3>
	
		<c:choose>
			<c:when test="${resultForDelete > 0}">
				<h3>DELETE SUCCESS</h3>
			</c:when>
			
			<c:otherwise>
				<h3>DELETE FAIL</h3>
			</c:otherwise>
		</c:choose>
			<a href="<%= request.getContextPath() %>/diary_list.dir">BACK TO LIST</a>
		</div>	
		
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>