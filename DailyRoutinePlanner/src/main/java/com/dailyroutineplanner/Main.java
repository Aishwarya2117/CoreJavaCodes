package com.dailyroutineplanner;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		 TaskManger tm= new TaskManger();
		 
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
			  choice=sc.nextInt();
			  
			  switch(choice) {
			  case 1: System.out.println("Enter task name");
			          String name=sc.nextLine();
			          System.out.println("Enter Task date (YYYY-DD-MM)");
                      LocalDate date= LocalDate.parse(sc.nextLine())
				  
			  
			  }
			 
		 }
        while(choice !=6);
		 
	}

}
