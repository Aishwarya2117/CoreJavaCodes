package com.atm;

import java.util.Scanner;

public class ATM {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public double balance=50000; 
	public int pin=1710;
	
	Scanner sc =new Scanner(System.in);
	
	//pin verification
	
	public boolean login() {
		 
	System.out.println("Welcome to ATM");
	 System.out.println("Enter your pin");
	 int enteredPin=sc.nextInt();
	 if(enteredPin==pin) {
		 System.out.println("Login Successful");
		 return true;
	 }
	 else
		 System.out.println("Invalid  pin");
	 return false;
	}
	
	
	

}
