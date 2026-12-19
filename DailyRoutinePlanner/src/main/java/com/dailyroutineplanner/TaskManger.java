package com.dailyroutineplanner;

import java.time.LocalDate;
import java.util.ArrayList;

public class TaskManger {

	private ArrayList<Task> tasks = new ArrayList<>();
	private int nextId=1;;

	// add task
	public void addTask(String taskName, LocalDate date) {
		Task task = new Task(nextId, taskName, date);
		tasks.add(task);
		nextId++;
		System.out.println("Task added successfully !!");
		

	}

	// view task
	public void viewTasks() {
		
		if (tasks.isEmpty()) {
			System.out.println("No task available ");
			return;
		}
		
		for (Task task : tasks) {
			System.out.println(task);
		}
	}

	// update task
	public void updateTaskStatus(int id, String status) {
		for (Task task : tasks) {
			if (task.getId() == id) {
				task.setStatus(status);
				System.out.println("Task status updated!!");
				return;
			}
		}
		System.out.println("Task not found !!!");
	}

	// delete task
	public void deleteTask(int id) {
		for (Task task : tasks) {
			if (task.getId() == id) {
				tasks.remove(task);
				System.out.println("Task deleted successfully !!");
				return;
			}
		}
		System.out.println("Task not found !!");
	}

	// progress percentage
	public void showProgress() {
		if (tasks.isEmpty()) {
			System.out.println("No Task available!!");
		}
		int Completed = 0;
		for (Task task : tasks) {
			if (task.getStatus().equals("Completed")) {
				Completed++;
			}
		}
		double percentage = (Completed * 100) / tasks.size();
		System.out.println("Total Tasks :" + tasks.size());
		System.out.println("Total completed tasks :" + Completed);
		System.out.println("Task completion " + percentage + " % ");
	}
	// exit

}
