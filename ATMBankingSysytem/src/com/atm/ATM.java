package com.atm;

import java.util.Scanner;

public class ATM {
	
	public double balance = 50000;
	public int pin = 1710;
    Scanner sc = new Scanner(System.in);

     public static void main(String[] args) {
		// TODO Auto-generated method 
      ATM atm =new ATM();
      
      if(atm.login()) {
      atm.showMenu();
      }
      else {
    	  System.out.println("Access denied");
      }
      }

	public void showMenu() {
        
		int choice ;
		do {
		System.out.println("=======Welcome to Show Menu of ATM========");
		System.out.println("1.Check Balance");
		System.out.println("2.Deposit Money");
		System.out.println("3.Withdraw Money");
		System.out.println("4.Change Pin");
		System.out.println("5.Exit");

		System.out.println("Enter your choice:");
		choice = sc.nextInt();
		switch (choice) {
		case 1:// check Balance
			checkBalance();
			break;

		case 2: // Deposit money
			deposit();
			break;

		case 3:// withdraw money
			withdraw();
			break;
		case 4:// change pin
			changePin();
			break;
		case 5:// exit
			System.out.println("You're exiting");
			System.out.println("-------Thank You!!-------");

		default:
			System.out.println("Invalid choice");
		}}
		while (choice != 5);
			
	}

	
	// pin verification

	public  boolean login() {

		System.out.println("Welcome to ATM");
		System.out.println("Enter your pin");
		int enteredPin = sc.nextInt();
		if (enteredPin == pin) {
			System.out.println("Login Successful");
			return true;
		} else
			System.out.println("Invalid  pin");
		return false;
	}

	// check balance
	public void checkBalance() {
		System.out.println("Your Balance is " + balance + " only!!");
	}

	// deposit Money
	public void deposit() {
		System.out.println("Enter deposit amount");
		double amount = sc.nextDouble();
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Amount deposited successfully!!!");
		}
		else
		{
			System.out.println("Invalid deposit amount!!");
		}
	}

	// Withdraw Money
	public void withdraw() {
		System.out.println("Enter withdraw amount");
		double withdrawAmount = sc.nextDouble();
		if (withdrawAmount <= 0) {
			System.out.println("Invalid amount");
		} else if (withdrawAmount > balance) {
			System.out.println("Insufficient balance");
		} else {
			balance = balance - withdrawAmount;
			System.out.println("Withdraw successfull !!");
		}
	}

	// change pin
	public void changePin() {

		System.out.println("Enter your current pin");
		int oldPin = sc.nextInt();

		if (oldPin == pin) {
			System.out.println("Enter your new pin");
			int newPin = sc.nextInt();
			if (newPin >= 1000 && newPin <= 9999) {
				pin = newPin;
				System.out.println("Pin changed successfully");
			} else {
				System.out.println("Pin must be 4 digit");
			}
		} else {
			System.out.println("Incorrent current pin");
		}
	}

}
