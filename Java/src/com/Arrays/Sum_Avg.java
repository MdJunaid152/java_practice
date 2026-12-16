package com.Arrays;

public class Sum_Avg {

	public static void main(String[] args) {
		int[] marks = { 99, 98, 97, 99, 94, 98 };
	//	System.out.println(marks);

		int sum = 0;
		int avg = 0;

		for (int m : marks) {
			sum = sum + m;
			avg = sum/marks.length;
		}
		System.out.println("Sum of the marks : " + sum);
		System.out.println("Avg of the marks : " + avg);

	}

}
