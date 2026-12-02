<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
</head>
<body>
    <jsp:include page="../include/header.jsp" />
    <jsp:include page="../include/nav.jsp" />

    <article>
        <div class="article_wrap">
            <h2>TO DO LIST</h2>

            <a href="<%= request.getContextPath() %>/todolist_write_form.tdl">
                WRITE TODO
            </a>
            &nbsp;&nbsp; | &nbsp;&nbsp;
            <a href="<%= request.getContextPath() %>/todolist_list.tdl">
    			TODO LIST
			</a>
			
        </div>
    </article>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>