<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	const writeForm = () => {
		console.log("writeForm()");
		
		let form = document.write_form;
		
		if (form.todo_content.value === '') {
		alert ("할 일을 입력해 주세요.");
		form.todo_content.focus();
		
		} else if (form.todo_expire_date.value === '') {
	        alert("만료일을 선택해 주세요.");
	        form.todo_expire_date.focus();

		
		} else {
		form.submit();
		
		}
		
	}
	
	const updateForm = () => {
		console.log("updateForm()");
		
		let form = document.update_form;
		
		if (form.todo_content.value === '') {
			alert ("할 일을 입력해 주세요.");
			form.todo_content.focus();
		
		 } else if (form.todo_expire_date.value === '') {
		    alert("만료일을 선택해 주세요.");
		    form.todo_expire_date.focus();
		
		} else {
			form.submit();
		
		}
		
	}
	
</script>