<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp"/>

<jsp:include page="../include/diary/diary.jsp"/>
</head>
<body>

	<jsp:include page="../include/header.jsp"/>
	<jsp:include page="../include/nav.jsp"/>
	
	<article>
		<div class = "article_wrap">
		
		<h3>다이어리 홈</h3>
		<a>원하는 옵션을 입력하시오.</a>
		
		
		<a href="${pageContext.request.contextPath}/diary_write_form.dir">다이어리 작성</a>
	    <a href="${pageContext.request.contextPath}/diary_list.dir">다이어리 목록</a>
		

		</div>
		
	
	</article>
	
	
	<jsp:include page="../include/footer.jsp"/>

</body>
</html>