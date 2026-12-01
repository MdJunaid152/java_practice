// 1.Write a Java program to print all even numbers between 1 and 50.
// 2.Write a Java program to find the sum of numbers from 1 to 100.
// 3.Write a Java program to print the multiplication table of a given number.
// 4.Write a Java program to print all factors of a given number.

package com.LoopingStatements;

import java.util.Scanner;

public class Task1911 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// 4.Write a Java program to print all factors of a given number.
		System.out.println("");

		System.out.println("Enter a number to find factor of a given number  : ");
		int factor = sc.nextInt();

		for (int q = 1; q <= factor; q++) {
			if (factor % q == 0) {
				System.out.println(q);

			}

		}

	}

}
