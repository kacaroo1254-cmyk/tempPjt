<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
<link rel="stylesheet" href="${pageContext.request.contextPath}/res/css/allowanceTracker/status.css">
</head>
<body>
	
	<jsp:include page="../include/header.jsp" />
	
	<jsp:include page="../include/nav.jsp" />
	
	<section>
	
		<div class="section_wrap">
		
			<h3>용돈 관리</h3>
			<p>원하는 메뉴를 선택하세요.</p>
			
			<div class="at_filter">
				<form action="${pageContext.request.contextPath}/allowanceTracker_status_form.ats" method="get" onsubmit="return validatePeriod();">
					<label for="startDate">시작일</label>
					<input type="date" id="startDate" name="startDate" value="${param.startDate}">
					
					<label for="endDate">종료일</label>
					<input type="date" id="endDate" name="endDate" value="${param.endDate}">
					
					<label for="type">거래 유형</label>
					<select id="type" name="type">
						<option value="all" <c:if test="${empty param.type or param.type == 'all'}">selected</c:if>>전체</option>
						<option value="income" <c:if test="${param.type == 'income'}">selected</c:if>>수입</option>
						<option value="expense" <c:if test="${param.type == 'expense'}">selected</c:if>>지출</option>
					</select>
					
					<button type="submit">검색</button>
					<a href="${pageContext.request.contextPath}/allowanceTracker_status_form.ats">초기화</a>
				</form>
			</div>
			
			<div class="at_list">
			
				<table>
				
					<thead>
					
						<tr>
						
							<th>날짜</th>
							<th>수입</th>
							<th>지출</th>
							<th>내역</th>
							<th>잔액</th>
							<th>관리</th>
							
						</tr>
						
					</thead>
					
					
					<tbody>
					
						<c:forEach var="item" items="${dtos}">
						
							<tr>
							
								<td>${item.reg_date}</td>
								<td>${item.income}</td>
								<td>${item.expense}</td>
								<td>${item.history}</td>
								<td>${item.total}원</td>
								<td>
								    <a class="at_modify_link" href="${pageContext.request.contextPath}/allowanceTracker_status_modify.ats?at_no=${item.at_no}">
								        수정
								    </a>
								    
								    <a class="at_delete_link" href="${pageContext.request.contextPath}/allowanceTracker_status_delete.ats?at_no=${item.at_no}"
									   onclick="return confirm('정말 삭제하시겠습니까?');">
									    삭제
									</a>
								</td>
							
							</tr>
						
						</c:forEach>

					</tbody>
				</table>
			
			</div>
			
			<script>
				function validatePeriod() {
					const startDate = document.getElementById("startDate").value;
					const endDate = document.getElementById("endDate").value;
					
					if (startDate && endDate && startDate > endDate) {
						alert("시작일은 종료일보다 늦을 수 없습니다.");
						return false;
					}
					return true;
				}
			</script>
		
		</div>
		
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>