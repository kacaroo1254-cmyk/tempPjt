package com.office.diary;

public class DiaryDto {

	private int	diary_no;
	private String diary_word;
	private String mem_id;
	private String diary_reg_date;
	private String diary_mod_date;
	
	public DiaryDto() {}





	public DiaryDto(int diary_no, String diary_word, String mem_id, String diary_reg_date, String diary_mod_date) {
		super();
		this.diary_no = diary_no;
		this.diary_word = diary_word;
		this.mem_id = mem_id;
		this.diary_reg_date = diary_reg_date;
		this.diary_mod_date = diary_mod_date;
	}







	public int getDiary_no() {
		return diary_no;
	}




	public void setDiary_no(int diary_no) {
		this.diary_no = diary_no;
	}




	public String getDiary_word() {
		return diary_word;
	}




	public void setDiary_word(String diary_word) {
		this.diary_word = diary_word;
	}




	public String getMem_id() {
		return mem_id;
	}




	public void setMem_id(String mem_id) {
		this.mem_id = mem_id;
	}




	public String getDiary_reg_date() {
		return diary_reg_date;
	}




	public void setDiary_reg_date(String diary_reg_date) {
		this.diary_reg_date = diary_reg_date;
	}




	public String getDiary_mod_date() {
		return diary_mod_date;
	}




	public void setDiary_mod_date(String diary_mod_date) {
		this.diary_mod_date = diary_mod_date;
	}







}
