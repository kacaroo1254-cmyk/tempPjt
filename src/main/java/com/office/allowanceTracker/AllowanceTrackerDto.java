package com.office.allowanceTracker;

public class AllowanceTrackerDto {
	
	private int at_no;
	private String mem_id;
	private int income;
	private int expense;	
	private String history;
	private int total;		
	private String reg_date;
	
	
	public AllowanceTrackerDto() {
		// TODO Auto-generated constructor stub
	}

	
	public AllowanceTrackerDto(String mem_id, int income, int expense, String history) {
		this.mem_id = mem_id;
		this.income = income;
		this.expense = expense;
		this.history = history;

	}
	

	public AllowanceTrackerDto(int at_no, String mem_id, int income, int expense, String history, int total,
			String reg_date) {
		this.at_no = at_no;
		this.mem_id = mem_id;
		this.income = income;
		this.expense = expense;
		this.history = history;
		this.total = total;
		this.reg_date = reg_date;
	}


	public String getMem_id() {
		return mem_id;
	}

	public void setMem_id(String mem_id) {
		this.mem_id = mem_id;
	}

	public int getIncome() {
		return income;
	}

	public void setIncome(int income) {
		this.income = income;
	}

	public int getExpense() {
		return expense;
	}

	public void setExpense(int expense) {
		this.expense = expense;
	}

	public String getHistory() {
		return history;
	}

	public void setHistory(String history) {
		this.history = history;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public String getReg_date() {
		return reg_date;
	}

	public void setReg_date(String reg_date) {
		this.reg_date = reg_date;
	}


	public int getAt_no() {
		return at_no;
	}

	public void setAt_no(int at_no) {
		this.at_no = at_no;
	}

	
	
}
