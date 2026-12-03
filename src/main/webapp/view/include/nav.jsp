<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<nav>
	<div class="nav_wrap">
		<a href="${pageContext.request.contextPath}">홈</a>
		&nbsp;&nbsp; | &nbsp;&nbsp;
		
		<c:choose>
		
			<c:when test="${empty sessionScope.signinedId}">
				<a href="${pageContext.request.contextPath}/signin_form.mem">로그인</a>
				&nbsp;&nbsp; | &nbsp;&nbsp;
				<a href="${pageContext.request.contextPath}/signup_form.mem">회원가입</a>
				&nbsp;&nbsp; | &nbsp;&nbsp;
			</c:when>
			
			<c:otherwise>
				<a href="${pageContext.request.contextPath}/signout.mem">로그아웃</a>
				&nbsp;&nbsp; | &nbsp;&nbsp;
				<a href="${pageContext.request.contextPath}/modify.mem">정보수정</a>
				&nbsp;&nbsp; | &nbsp;&nbsp;
				<a href="${pageContext.request.contextPath}/allowanceTracker_home.ats">용돈기입장</a>
				&nbsp;&nbsp; | &nbsp;&nbsp;
				<a href="${pageContext.request.contextPath}/diary_service.dir">다이어리 서비스</a>
				&nbsp;&nbsp; | &nbsp;&nbsp;
				<a href="${pageContext.request.contextPath}/todolist.tdl">할일목록</a>
				&nbsp;&nbsp; | &nbsp;&nbsp;
			</c:otherwise>
			
		</c:choose>
	
		
	</div>
</nav>