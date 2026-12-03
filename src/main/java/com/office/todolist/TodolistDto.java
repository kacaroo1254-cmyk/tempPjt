package com.office.todolist;

public class TodolistDto {
	
	
		private int todo_no; 
		private String mem_id;	
		private String todo_content;
		private int todo_complete;
		private String todo_RegDate;
		private String todo_expire_date;
		
		public TodolistDto() {}

		public TodolistDto(int todo_no, String mem_id, String todo_content, int todo_complete, String todo_RegDate, String todo_expire_date) {
			super();
			this.todo_no = todo_no;
			this.mem_id = mem_id;
			this.todo_content = todo_content;
			this.todo_complete = todo_complete;
			this.todo_RegDate = todo_RegDate;
			this.todo_expire_date = todo_expire_date;
		}
		
		

	

		public TodolistDto(String mem_id, String todo_content, String todo_expire_date) {
			super();
			this.mem_id = mem_id;
			this.todo_content = todo_content;
			this.todo_expire_date = todo_expire_date;
		}

		public int getTodo_no() {
			return todo_no;
		}

		public void setTodo_no(int todo_no) {
			this.todo_no = todo_no;
		}

		public String getMem_id() {
			return mem_id;
		}

		public void setMem_id(String mem_id) {
			this.mem_id = mem_id;
		}

		public String getTodo_content() {
			return todo_content;
		}

		public void setTodo_content(String todo_content) {
			this.todo_content = todo_content;
		}

		public int getTodo_complete() {
			return todo_complete;
		}

		public void setTodo_complete(int todo_complete) {
			this.todo_complete = todo_complete;
		}

		public String getTodo_RegDate() {
			return todo_RegDate;
		}

		public void setTodo_RegDate(String todo_RegDate) {
			this.todo_RegDate = todo_RegDate;
		}
		
		public String getTodo_expire_date() {
			return todo_expire_date;
		}

		public void setTodo_expire_date(String todo_expire_date) {
			this.todo_expire_date = todo_expire_date;
		}

	
		
		
	
}