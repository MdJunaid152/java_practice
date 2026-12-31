package com.Arrays;

public class _3X3Matrix {

	public static void main(String[] args) {
		int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
		for(int[] a1 : arr) {
			for(int a : a1) {
				System.out.print(a + " ");
			}
			System.out.println();
		}

	}

}
