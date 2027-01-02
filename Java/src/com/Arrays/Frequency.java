//WAP to find the frequency count for given number from a given array..!
package com.Arrays;

public class Frequency {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 1, 1, 3, 4, 5, 6 };
		int maxCount = 0;
		int maxElement = arr[0];

		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
				}
			}
			if (count > maxCount) {
				maxCount = count;
				maxElement = arr[i];
			}
		}
		System.out.println("Max occurance count is : " + maxCount);
		System.out.println("Max Element is : " + maxElement);

	}

}
