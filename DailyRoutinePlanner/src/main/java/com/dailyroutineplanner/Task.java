package com.dailyroutineplanner;

import java.time.LocalDate;

public class Task {
	
	public int id;   
	public String taskName;
	public LocalDate taskDate;
	public String status;
	
	public Task(int id, String taskName, LocalDate taskDate) {
		super();
		this.id = id;
		this.taskName = taskName;
		this.taskDate = taskDate;
		this.status = "pending";
	}
	

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTaskName() {
		return taskName;
	}
	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}
	public LocalDate getTaskDate() {
		return taskDate;
	}
	public void setTaskDate(LocalDate taskDate) {
		this.taskDate = taskDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "Task [id=" + id + ", taskName=" + taskName + ", taskDate=" + taskDate + ", status=" + status + "]";
	}
	 
	

}
