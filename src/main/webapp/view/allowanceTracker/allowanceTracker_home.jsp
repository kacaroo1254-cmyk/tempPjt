<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
<link rel="stylesheet" href="${pageContext.request.contextPath}/res/css/allowanceTracker/home.css">
</head>
<body>
	
	<jsp:include page="../include/header.jsp" />
	
	<jsp:include page="../include/nav.jsp" />
	
	<section>
	
		<div class="section_wrap">
		
			<h3>용돈 관리</h3>
			<p>원하는 메뉴를 선택하세요.</p>
			
			<div class="at_balance">
				<span>현재 잔액</span>
				<strong>${balance}원</strong>
			</div>
			
			<div class="at_list">
			
				<a href="${pageContext.request.contextPath}/allowanceTracker_expense_form.ats">지출 작성</a>
				
				<a href="${pageContext.request.contextPath}/allowanceTracker_income_form.ats">수입 작성</a>
				
				<a href="${pageContext.request.contextPath}/allowanceTracker_status_form.ats">현황 보기</a>
			
			</div>
		
		</div>
		
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>