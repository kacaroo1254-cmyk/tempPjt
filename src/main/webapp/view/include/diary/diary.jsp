<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	const writeForm = () => {
		console.log("writeForm()");
		
		let form = document.write_form;
		if(form.diaryWord.value === ''){
			
			alert("Please input diary")
			form.diaryWord.focus();
			
		}else {
			form.submit();
			
		}	
		
	}

	const deleteForm = (button) =>{
		
		console.log("deleteForm() CALLED");
		
		let form = button.form;
		let result = confirm('정말 삭제하시겠습니까?');
		
		if(result === true){
			
			form.submit();
			
		}
		
	}
	
	
	const modifyForm = () => {
		
		console.log('modifyForm() CALLED')
		
		let form = document.modify_form;
		
		if(form.diaryWord.value.trim() === ''){
			
			alert('Input diaryword')
			form.diaryWord.focus();
			
		}else{
			form.submit();
			
		}		
	}

	
	const searchDiary = () => {
		
		console.log("searchDiary() CALLED");
		
		let form = document.search_form;
		
		form.submit();
	}

</script>