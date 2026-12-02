<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>

	const expenseConfirmForm = () => {
		
		console.log("expenseConfirmForm() 호출됨");
		
		let form = document.expense_confirm_form;
		
		if (form.expense.value === "") {
			alert("지출 금액을 입력하세요.");
			form.expense.focus();
			
		} else if (form.history.value === "") {
			alert("설명을 입력하세요.");
			form.history.focus();
			
		} else {
			form.submit();
			
		}
	}
	
	
	const incomeConfirmForm = () => {
		
		console.log("incomeConfirmForm() 호출됨");
		
		let form = document.income_confirm_form;
		
		if (form.income.value === "") {
			alert("수입 금액을 입력하세요.");
			form.income.focus();
			
		} else if (form.history.value === "") {
			alert("설명을 입력하세요.");
			form.history.focus();
			
		} else {
			form.submit();
			
		}
	}
	
	
	const modifyForm = () => {
		
		console.log("modifyForm() 호출됨");
		
		let form = document.modify_form;
		
		if (form.reg_date.value === "") {
			alert("날짜와 시간을 입력하세요.");
			form.reg_date.focus();
			
		} else if (form.income.value === "") {
			alert("수입 금액을 입력하세요.");
			form.income.focus();
			
		} else if (form.expense.value === "") {
			alert("지출 금액을 입력하세요.");
			form.expense.focus();
			
		} else if (form.history.value === "") {
			alert("설명을 입력하세요.");
			form.history.focus();
			
		} else {
			form.submit();
			
		}
	}
		
</script>