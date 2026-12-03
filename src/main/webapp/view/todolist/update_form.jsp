<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
<link rel="stylesheet" href="<%= request.getContextPath() %>/res/css/todolist/todolist.css">
<jsp:include page="../include/todolist/todolist.jsp" />

</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<jsp:include page="../include/nav.jsp" />
	
	<section>
		<div class="section_wrap">
		
			<h2>UPDATE TODO</h2>
            <p>오늘의 할 일을 수정해 보세요.</p>
		
			
			<form 
			    action="${pageContext.request.contextPath}/todolist_update.tdl"
			    name="update_form"
			    method="POST"
			    class="todo_form">
			
			    <input type="hidden" name="todo_no" value="${todolistDto.todo_no}">

    			<input class="todo_input" type="text" name="todo_content" value="${todolistDto.todo_content}"
           		placeholder="수정할 내용을 입력하세요." />
           		
           		<label for="todo_expire_date">만료일</label>

				<input class="todo_input" type="date" id="todo_expire_date" name="todo_expire_date" value="${todolistDto.todo_expire_date}" required>

    			<br>
    			
				<div class="button_wrap">
				
    			<input class="btn_write" type="button" value="수정하기" onclick="updateForm()" />
    			<input class="btn_reset" type="reset" value="초기화" />
    			</div>
			</form>
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>