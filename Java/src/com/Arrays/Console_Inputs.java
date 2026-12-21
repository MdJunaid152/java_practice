package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Console_Inputs {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an Array : ");
		int size = sc.nextInt();
		int[] numbers = new int[size];
		System.out.println("Enter the values : ");
		for (int i = 0; i < numbers.length; i++) {
			numbers[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(numbers));

	}

}
