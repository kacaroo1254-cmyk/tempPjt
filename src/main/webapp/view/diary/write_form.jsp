<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp"/>

<link href="./res/css/diary/diary.css" rel="stylesheet">

<jsp:include page="../include/diary/diary.jsp"/>
</head>
<body>

	<jsp:include page="../include/header.jsp"/>
	<jsp:include page="../include/nav.jsp"/>
	
	<section>
		<div class = "article_wrap">
			<form 
			action="<%= request.getContextPath() %>/write_confirm.dir"
			name="write_form"
			method="post">
			
			<h2>My Diary</h2>
            <p>오늘의 하루를 기록해 보세요.</p>

            <textarea
                class="basic_input"
                name="diaryWord"
                placeholder="Input diary!!"></textarea>

            <div class="button_wrap">
                <input class="basic_input_button"
                       type="submit" value="WRITE">

                <input class="basic_input_button"
                       type="reset" value="RESET">
            </div>

			</form>
		</div>
	
	
	</section>
	
	
	<jsp:include page="../include/footer.jsp"/>

</body>
</html>