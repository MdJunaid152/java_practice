package com.CaseStudy;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {

	public static void main(String[] args) {
		Random random = new Random();
		Scanner scanner = new Scanner(System.in);

		// 1. Generate a random number between 1 and 100
		int targetNumber = random.nextInt(100) + 1;
		int maxChances = 3;
		boolean hasWon = false;

		System.out.println("Welcome to the Guess the Random Number Game!");
		System.out.println("I have selected a number between 1 and 100.");
		System.out.println("You have " + maxChances + " chances to guess it.\n");

		// 2. Allow the user a maximum of 3 chances
		for (int attempt = 1; attempt <= maxChances; attempt++) {
			System.out.print("Attempt " + attempt + " - Enter your guess: ");
			int userGuess = scanner.nextInt();

			// 5. Check if the guess is correct
			if (userGuess == targetNumber) {
				System.out.println("Congratulations! You guessed the correct number.");
				hasWon = true;
				break;
			}
			// 3. Check if the guess is too low
			else if (userGuess < targetNumber) {
				System.out.println("Too Low! Try Again.");
			}
			// 4. Check if the guess is too high
			else {
				System.out.println("Too High! Try Again.");
			}
		}

		// 6. If the user fails within 3 chances, display Game Over and reveal the
		// number
		if (!hasWon) {
			System.out.println("\nGame Over! The correct number was: " + targetNumber);
		}

		scanner.close();
	}
}