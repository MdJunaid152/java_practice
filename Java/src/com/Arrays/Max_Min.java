package com.Arrays;

public class Max_Min {

	public static void main(String[] args) {
		int[] arr = { 10, 4, 12, 24, 36, -4,  3, -2 };

		int min = arr[0];
		int max = arr[0];

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			} else if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Min: " + min);
		System.out.println("Max: " + max);
	}
}
