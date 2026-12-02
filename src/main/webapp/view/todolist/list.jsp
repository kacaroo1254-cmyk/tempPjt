<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
//<link href="./res/css/member/signup_form.css" rel="stylesheet" type="text/css">

<jsp:include page="../include/todolist/todolist.jsp" />

</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<jsp:include page="../include/nav.jsp" />
	
	<article>
		<div class="article_wrap">
		
		
		<h3>THIS PAGE IS MY TODO LIST.</h3>
			
		<table border ="1">
			<thead>
				<tr>
				    <td>todo_no</td>
				    <td>todo_content</td>
				    <td>todo_complete</td>
				    <td>todo_RegDate</td>
				    <td>관리</td>
				</tr>
		</thead>
			<tbody>
			
				<c:forEach var="item" items="${myTodolist}">
					<tr>
					    <td>${item.todo_no}</td>
					    <td>${item.todo_content}</td>
					    <td>${item.todo_complete == 1 ? '완료' : '미완료'}</td>
					    <td>${item.todo_RegDate}</td>
					    <td>
   						 <form action="<%= request.getContextPath() %>/todolist_complete.tdl" method="post">
        					<input type="hidden" name="todo_no" value="${item.todo_no}">
        					<input type="submit" value="완료">
    					</form>
    					
    					 <form action="<%= request.getContextPath() %>/todolist_delete.tdl" method="post"
          					onsubmit="return confirm('정말 삭제할까요?');">
        					<input type="hidden" name="todo_no" value="${item.todo_no}">
        					<input type="submit" value="삭제">
    					</form>
    					
    					<form action="<%= request.getContextPath() %>/todolist_update_form.tdl" method="post">
        					<input type="hidden" name="todo_no" value="${item.todo_no}">
        					<input type="submit" value="수정">
    					</form>
    					
						</td>
					</tr>
				</c:forEach>
			
		
				
			</tbody>
		</table>
		
		
		</div>
	</article>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>