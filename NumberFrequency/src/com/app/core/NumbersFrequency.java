package com.app.core;

import java.util.Scanner;

public class NumbersFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int arr[] = { 1, 2, 2, 3, 4, 5, 5, 4, 5, 5, 1, 1, 2 };

		System.out.println("Enter a number to find its frequency in array ");
		int num = sc.nextInt();
		System.out.println("****** Frequency of provided element of an array *****");
		numFrequency(arr, num);
        System.out.println("          ");
		System.out.println("****** Frequency of every element of an array *****");
		NumbersFrequency nf = new NumbersFrequency();
		nf.allNumFrequency(arr);

	}

	// *********Frequency of provided number

	static void numFrequency(int[] arr, int num) {
		int cnt = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == num) {
				cnt++;
			}
		}
		System.out.println("Frequency of " + num + " is " + cnt);
	}

	void allNumFrequency(int[] arr) {

		for (int i = 0; i < arr.length; i++) {
			int cntall = 1;
			if (arr[i] != -1) {
				for (int j = i + 1; j < arr.length; j++) {
					if (arr[i] == arr[j]) {
						cntall++;
						arr[j] = -1;
					}
				}
				System.out.println("Frequency of " + arr[i] + "is " + cntall);
			}
		}

	}

}
