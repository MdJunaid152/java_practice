package com.Arrays;

public class Ages {

	public static void main(String[] args) {
		int[] ages;

		ages = new int[5];

		ages[0] = 21;
		ages[1] = 22;
		ages[2] = 23;
		ages[3] = 24;
		ages[4] = 25;

		for (int age : ages) {
			System.out.println(age);
		}
		
//		for(int i=0 ; i < ages.length; i++) {
//			System.out.println(ages[i]);
//		}

	}

}
