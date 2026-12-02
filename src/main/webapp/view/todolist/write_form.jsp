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
			    method="POST">
			
			    <input class="basic_input" type="text" name="todo_content" placeholder="Input todo!!">
			    <br>			    
			    <input class="basic_input_button" type="button" value="WRITE" onclick="writeForm();">
			    <input class="basic_input_button" type="reset" value="RESET">
			</form>
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>