<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />


<jsp:include page="../include/todolist/todolist.jsp" />
<link rel="stylesheet" href="<%= request.getContextPath() %>/res/css/todolist/todolist.css">
</head>
<body>
	
	<jsp:include page="../include/header.jsp" />

	<jsp:include page="../include/nav.jsp" />
	
	<section>
		<div class="section_wrap">
		
		
		<h3>THIS PAGE IS MY TODO LIST.</h3>
			
		<table class="todo_table">
			<thead>
				<tr>
				    <td>todo_no</td>
				    <td>todo_content</td>
				    <td>todo_complete</td>
				    <td>todo_RegDate</td>
				    <td>만료일</td>
				    <td>관리</td>
				</tr>
		</thead>
			<tbody>
			
				<c:forEach var="item" items="${myTodolist}">
					<tr>
					    <td>${item.todo_no}</td>
					    <td class="${not empty item.todo_expire_date and item.todo_expire_date < today
    						? 'todo_expired'
    						: (item.todo_complete == 1 ? 'todo_done' : '')}">
   							${item.todo_content}
						</td>
					    <td>
    						<span class="${item.todo_complete == 1 ? 'status_complete' : 'status_incomplete'}">
       						 ${item.todo_complete == 1 ? '완료' : '미완료'}
   							 </span>
						</td>
					    <td>${item.todo_RegDate}</td>
					    <td>${item.todo_expire_date}</td>
					    <td>
   						 <form action="<%= request.getContextPath() %>/todolist_complete.tdl" method="post">
        					<input type="hidden" name="todo_no" value="${item.todo_no}">
        					<input type="submit" value="완료" class="btn_complete">
    					</form>
    					
    					 <form action="<%= request.getContextPath() %>/todolist_delete.tdl" method="post"
          					onsubmit="return confirm('정말 삭제할까요?');">
        					<input type="hidden" name="todo_no" value="${item.todo_no}">
        					<input type="submit" value="삭제" class="btn_delete">
    					</form>
    					
    					<form action="<%= request.getContextPath() %>/todolist_update_form.tdl" method="post">
        					<input type="hidden" name="todo_no" value="${item.todo_no}">
        					<input type="submit" value="수정" class="btn_update">
    					</form>
    					
						</td>
					</tr>
				</c:forEach>
			
		
				
			</tbody>
		</table>
		
		
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>