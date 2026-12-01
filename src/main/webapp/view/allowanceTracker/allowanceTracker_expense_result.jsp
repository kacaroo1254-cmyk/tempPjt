<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
</head>
<body>
	
	<jsp:include page="../include/header.jsp" />
	
	<jsp:include page="../include/nav.jsp" />
	
	<section>
	
		<div class="section_wrap">
			
			<c:choose>
			
				<c:when test="${resultForAddExpense > 0}">
					<p>지출 작성이 완료되었습니다.</p>
				</c:when>
				
				<c:otherwise>
					<p>지출 작성에 실패했습니다. 다시 시도해주세요.</p>
				</c:otherwise>
			
			</c:choose>
			
		</div>
		
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>