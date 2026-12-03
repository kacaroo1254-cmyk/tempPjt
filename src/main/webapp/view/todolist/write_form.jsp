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
		
			<h2>WRITE TODO</h2>
			<p>오늘 해야 할 일을 작성해 보세요.</p>
		
			
			<form 
			    action="<%= request.getContextPath() %>/write_confirm.tdl"
			    name="write_form"
			    method="POST"
			    class="todo_form">
			
			    <input class="todo_input" type="text" name="todo_content" placeholder="할 일을 입력하세요.">
			    <br>	
			    <div class="expire_date_wrap">
    				<label for="todo_expire_date">만료일</label>

   					 <input class="todo_input" type="date" id="todo_expire_date" name="todo_expire_date" required>
				
				</div>
				
			   <div class="button_wrap">		    
			    <input class="btn_write" type="button" value="등록하기" onclick="writeForm();">
			    <input class="btn_reset" type="reset" value="초기화">
			   </div>
			   
			</form>
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>