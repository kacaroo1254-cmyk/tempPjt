<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	const writeForm = () => {
		console.log("writeForm()");
		
		let form = document.write_form;
		
		if (form.todo_content.value === '') {
		alert ("please input todo!!");
		form.todo_content.focus();
		
		} else {
		form.submit();
		
		}
		
	}
	
	const updateForm = () => {
		console.log("updateForm()");
		
		let form = document.update_form;
		
		if (form.todo_content.value === '') {
		alert ("please input todo!!");
		form.todo_content.focus();
		
		} else {
		form.submit();
		
		}
		
	}
	
</script>