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
			
			<div class="at_list">
			
				<table>
				
					<thead>
					
						<tr>
						
							<th>날짜</th>
							<th>수입</th>
							<th>지출</th>
							<th>내역</th>
							<th>합계</th>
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
								<td>${item.total}</td>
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
		
		</div>
		
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>