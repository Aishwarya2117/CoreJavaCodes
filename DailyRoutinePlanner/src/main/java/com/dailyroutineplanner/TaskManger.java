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
	//delete task
	//progress percentage
	//exit

}
