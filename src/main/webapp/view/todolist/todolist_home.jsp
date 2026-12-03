<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />
 <link rel="stylesheet" href="<%= request.getContextPath() %>/res/css/todolist/todolist.css">
</head>

<body>
    <jsp:include page="../include/header.jsp" />
    <jsp:include page="../include/nav.jsp" />

    <section>
        <div class="section_wrap todo_home">
            <h2>TO DO LIST</h2>
             <p>오늘 해야 할 일을 기록하고 관리해 보세요!</p>
             
             
 			<div class="home_button_wrap">
            <a href="<%= request.getContextPath() %>/todolist_write_form.tdl" class="home_btn_write">
                WRITE TODO
            </a>
            &nbsp;&nbsp; | &nbsp;&nbsp;
            <a href="<%= request.getContextPath() %>/todolist_list.tdl" class="home_btn_list">
    			TODO LIST
			</a>
			
        </div>
    </section>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>