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
			
			<div class="ats_list">
			
				<form 
				action="${pageContext.request.contextPath}/allowanceTracker_expense_confirm.ats" 
				method="post"
				name="expense_confirm_form">
				
					<label for="expense">지출 금액:</label>
					<input type="number" name="expense" required>
					
					<label for="description">설명:</label>
					<input type="text" name="history" required>
					
					<input type="button" value="지출 작성" onclick="expenseConfirmForm()">
				
				</form>
			
			</div>
		
		</div>
		
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>