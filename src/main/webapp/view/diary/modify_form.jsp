<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
			
			<h2>MODIFY FORM</h2>
			
			<form 
			action="<%= request.getContextPath() %>/diary_modify_confirm.dir"
			name="modify_form"
			method="post">
			
			<input type="hidden" name="diary_no" value="${selectedDiaryDto.diary_no}">
			
			<p>오늘의 하루를 기록해 보세요.</p>

            <textarea
                class="basic_input"
                name="diaryWord"
                placeholder="Input diary!!"><c:out value="${selectedDiaryDto.diary_word}"/></textarea>
			
            <div class="button_wrap">
            
            	<input class="basic_button" type="button" value="MODIFY" onclick="modifyForm()">
 
                <input class="basic_input_button"
                       type="reset" value="RESET">                                    
            </div>
		
			</form>
		</div>
	
	
	</section>
	
	
	<jsp:include page="../include/footer.jsp"/>

</body>
</html>