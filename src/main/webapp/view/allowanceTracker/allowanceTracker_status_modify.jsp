<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
<jsp:include page="../include/allowanceTracker/allowanceTracker.jsp" />
</head>
<body>
	
	<jsp:include page="../include/header.jsp" />
	
	<jsp:include page="../include/nav.jsp" />
	
	<section>
	
		<div class="section_wrap">
		
			<h3>용돈 관리</h3>
			<p>원하는 메뉴를 선택하세요.</p>
			
			<div class="at_list">
			
				<form 
				action="${pageContext.request.contextPath}/allowanceTracker_status_modify_confirm.ats" 
				method="post" 
				name="modify_form">
				
					<input type="hidden" name="at_no" value="${selectedDto.at_no}">
					<br>
					<input type="number" name="income" value="${selectedDto.income}" placeholder="Input income">
					<br>
					<input type="number" name="expense" value="${selectedDto.expense}" placeholder="Input expense">
					<br>
					<input type="text" name="history" value="${selectedDto.history}" placeholder="Input history">
					<br>
					<input type="button" value="수정" onclick="modifyForm()">
				
				
				</form>
			
			</div>
		
		</div>
		
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>