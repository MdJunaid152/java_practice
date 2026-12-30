//WAP to create an array from two different arrays..!
package com.Arrays;

import java.util.Arrays;

public class ArraytoArray {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3 };
		int[] b = { 4, 5 };
		int[] c = new int[a.length + b.length];

		for (int i = 0; i < a.length; i++) {
			c[i] = a[i];
		}
		for (int j = 0; j < b.length; j++) {
			c[a.length + j] = b[j];
		}
		System.out.println(Arrays.toString(c));

	}

}
