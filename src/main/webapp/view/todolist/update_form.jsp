<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />

<jsp:include page="../include/todolist/todolist.jsp" />

</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<jsp:include page="../include/nav.jsp" />
	
	<article>
		<div class="article_wrap">
		
			
			<form 
			    action="${pageContext.request.contextPath}/todolist_update.tdl"
			    name="update_form"
			    method="POST">
			
			    <input type="hidden" name="todo_no" value="${todolistDto.todo_no}">

    			<input type="text" name="todo_content" value="${todolistDto.todo_content}"
           		placeholder="수정할 내용을 입력하세요." />

    			<br>

    			<input type="button" value="정보수정" onclick="updateForm()" />
    			<input type="reset" value="초기화" />
			</form>
		</div>
	</article>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>