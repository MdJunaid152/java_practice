package com.Arrays;

import java.util.Arrays;

public class Task {

	public static void main(String[] args) {

		int n = 4;
		int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };

		for (int i = 0; i < arr.length; i++) {
			// 1. Reverse the elements in even-indexed rows (i = 0, 2)
			if (i % 2 == 0) {
				int start = 0;
				int end = arr[i].length - 1;
				while (start < end) {
					int temp = arr[i][start];
					arr[i][start] = arr[i][end];
					arr[i][end] = temp;
					start++;
					end--;
				}
			}

			// 2. Transform elements based on row/column index
			for (int j = 0; j < arr[i].length; j++) {
				if (i % 2 != 0 && i != j) {
					arr[i][j] *= 2;
				}
				if (i == j) {
					arr[i][j] *= arr[i][j];
				}
			}
		}

		// Print the resulting 2D array
		for (int[] row : arr) {
			System.out.println(Arrays.toString(row));
		}
	}
}