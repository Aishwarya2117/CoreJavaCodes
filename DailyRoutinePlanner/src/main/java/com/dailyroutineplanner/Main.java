package com.dailyroutineplanner;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		TaskManger manager = new TaskManger();

		int choice;

		do {
			System.out.println("=========Daily Routine Planner============");
			System.out.println("1.Add Task ");
			System.out.println("2.View Task");
			System.out.println("3.Update Task Status");
			System.out.println("4.Delete Task");
			System.out.println("5.Progress Percent");
			System.out.println("6.Exit");

			System.out.println("Enter your choice");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				sc.nextLine();
				System.out.println("Enter task name");
				String name = sc.nextLine();
				System.out.println("Enter Task date (YYYY-MM-DD)");
				LocalDate date = LocalDate.parse(sc.nextLine());
				manager.addTask(name, date);
				System.out.println("Task Added successfully!!");

				break;

			case 2:
				System.out.println("Showing All tasks ");
				manager.viewTasks();
				break;
			case 3:
				System.out.println("Enter task id ");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Choose status");
				System.out.println("1.Pending");
				System.out.println("2.Completed");
				System.out.println("3.Missed");
				int statusChoice = sc.nextInt();
				String status;

				switch (statusChoice) {
				case 1:
					status = "Pending";
					manager.updateTaskStatus(id, status);
					break;
				case 2:
					status = "Completed";
					manager.updateTaskStatus(id, status);
					break;

				case 3:
					status = "Missed";
					manager.updateTaskStatus(id, status);
					break;
				default:
					System.out.println("Incorrect Status!!!");
				
				}
				break;
			case 4:
				System.out.println("Enter id to delete task");
				int deleteId = sc.nextInt();
				manager.deleteTask(deleteId);
				break;
			case 5:
				System.out.println("Finding progress");
				manager.showProgress();
				break;
			case 6:
				System.out.println("Thank you for using daily planner");
				break;
			default:
				System.out.println("Invalid choice!!!");

			}

		} while (choice != 6);

	}

}
