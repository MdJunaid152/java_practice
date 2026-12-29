package com.Arrays;

import java.util.Arrays;

public class Product_Of_Arrays {

// Write java program for product of array except self element of array 
// Eg: arr = {1,2,3,4,5}
// Output : {120,60,40,30,24}

//	public static void main(String[] args) {
//		int[] arr = { 1, 2, 3, 4, 5 };
//		//int[] result = new int[arr.length];
//
//		for (int i = 0; i < arr.length; i++) {
//			int prod = 1;
//			for (int j = i; j < arr.length; j++) {
//				if (i != j) {
//					prod = prod * arr[j];
//				}
//			}
//			arr[i] = prod;
//		}
//
//		//System.out.println(Arrays.toString(arr));
//		for (int i = 0; i < arr.length; i++) {
//			System.out.println(arr[i]);
//		}
//	
//	}
//}//
	

	    public static void main(String[] args) {
	        int[] arr = {1, 2, 3, 4, 5};
	        int totalProduct = 1;

	        for (int num : arr) {
	            totalProduct *= num;
	        }

	        for (int i = 0; i < arr.length; i++) {
	            arr[i] = totalProduct / arr[i];
	        }

	        System.out.println(Arrays.toString(arr));
	    }
	}