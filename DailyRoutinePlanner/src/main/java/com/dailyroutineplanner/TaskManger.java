package com.dailyroutineplanner;

import java.time.LocalDate;
import java.util.ArrayList;

public class TaskManger {
	
	private ArrayList<Task> tasks= new ArrayList<>();
	private int Id;
	
	//add task
	public void addTask(String taskName, LocalDate date) {
		Task task= new Task(Id, taskName, date);
		tasks.add(task);
		Id++;
		System.out.println("Task added successfully !!");
		
	}
	//view task
	 public void viewTasks() {
		 if(tasks.isEmpty()) {
			 System.out.println("No task available ");
		}
		 System.out.println("Id | Name | Date | Status ");
		 for(Task task :tasks) {
			 System.out.println(tasks);
		 }
	 }
	 
	//update task
	 public void updateTaskStatus(int id, String status) {
		 for(Task task :tasks) {
			 if(task.getId() == id) {
				 task.setStatus(status);
				 System.out.println("Task status updated!!");
				 return;
			 }
		 }System.out.println("Task not found !!!");
		  }
	 
	//delete task
	 public void deleteTask(int id) {
		 for(Task task:tasks) {
			 if(task.getId()==id) {
				 tasks.remove(task);
				 System.out.println("Task deleted successfully !!");
				 return;
			 }
		 }
		 System.out.println("Task not found !!");
		 }
	 
	//progress percentage
	 public void showProgress() {
		 if(tasks.isEmpty()) {
			 System.out.println("No Task available!!");
		 }
		 int completed=0;
		 for(Task task:tasks) {
			 if(task.getStatus().equals("completed")) {
				 completed++;
			 }
		 } 
		 double percentage= (completed *100)/tasks.size();
		 System.out.println("Total Tasks :"+ tasks.size());
		 System.out.println("Total completed tasks :"+completed);
		 System.out.println("Task completion "+ percentage + " % ");
	 }
	//exit

}
