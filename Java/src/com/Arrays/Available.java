package com.Arrays;

import java.util.Scanner;

public class Available {

	public static void main(String[] args) {
		int[] arr = { 7, 45, 18, 33, 4, 77, 8, 1, 9, 66, 99 };
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Jersey No. whether it is available or not..?");
		int jno = sc.nextInt();
		boolean found = false;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == jno) {
				System.out.println("Jersey No. found from my Team ");
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("The Given Jersey No. not found..!");
		}

	}

}
