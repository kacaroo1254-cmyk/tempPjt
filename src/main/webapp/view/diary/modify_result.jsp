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
	
<script>

	alert("MODIFY SUCCESS");
	
	location.href = "${pageContext.request.contextPath}/diary_list.dir";

</script>
	
	
	<jsp:include page="../include/footer.jsp"/>

</body>
</html>