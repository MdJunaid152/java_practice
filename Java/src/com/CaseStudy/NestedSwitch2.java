/*Q . Bank wants to develop an ATM application for its customers to perform basic banking transactions.
 *    When a customer inserts an ATM card, the system should ask them to select either a Savings Account or Current Account.
 *    If the customer selects Savings Account, display the Savings Account transaction menu;
 *    If they select Current Account, display the Current Account transaction menu. 
 *    The transaction menu should contain Check Balance, Deposit Money, Withdraw Money, and Exit options.
 *    For deposits and withdrawals, update the selected account balance and check whether sufficient balance is available 
 *    before withdrawal.
 *    Display the updated balance and appropriate messages based on the customer's selection using nested switch statements in Java.
 */

package com.CaseStudy;

import java.util.Scanner;

public class NestedSwitch2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double savingsBalance = 25000;
		double currentBalance = 50000;

		System.out.println("Welcome to ATM Banking System");
		System.out.println("Please insert your ATM card");

		System.out.println("\nSelect Account Type:");
		System.out.println("1. Savings Account");
		System.out.println("2. Current Account");

		System.out.print("\nEnter your choice: ");
		int accountType = sc.nextInt();

		switch (accountType) {

		case 1:

			System.out.println("\nSavings Account Selected");

			int savingsChoice;

			do {
				System.out.println("\n----- Savings Account Menu -----");
				System.out.println("1. Check Balance");
				System.out.println("2. Deposit Money");
				System.out.println("3. Withdraw Money");
				System.out.println("4. Exit");

				System.out.print("\nEnter your choice: ");
				savingsChoice = sc.nextInt();

				switch (savingsChoice) {

				case 1:
					System.out.println("Available Balance: " + savingsBalance);
					break;

				case 2:
					System.out.print("Enter deposit amount: ");
					double deposit = sc.nextDouble();

					if (deposit > 0) {
						savingsBalance += deposit;
						System.out.println("Amount deposited successfully");
						System.out.println("Updated Balance: " + savingsBalance);
					} else {
						System.out.println("Invalid deposit amount");
					}
					break;

				case 3:
					System.out.print("Enter withdrawal amount: ");
					double withdraw = sc.nextDouble();

					if (withdraw <= 0) {
						System.out.println("Invalid withdrawal amount");
					} else if (withdraw <= savingsBalance) {
						savingsBalance -= withdraw;
						System.out.println("Please collect your cash");
						System.out.println("Updated Balance: " + savingsBalance);
					} else {
						System.out.println("Insufficient Balance");
					}
					break;

				case 4:
					System.out.println("Thank you for using ATM");
					break;

				default:
					System.out.println("Invalid choice");
				}

			} while (savingsChoice != 4);

			break;

		case 2:

			System.out.println("\nCurrent Account Selected");

			int currentChoice;

			do {
				System.out.println("\n----- Current Account Menu -----");
				System.out.println("1. Check Balance");
				System.out.println("2. Deposit Money");
				System.out.println("3. Withdraw Money");
				System.out.println("4. Exit");

				System.out.print("Enter your choice: ");
				currentChoice = sc.nextInt();

				switch (currentChoice) {

				case 1:
					System.out.println("Available Balance: " + currentBalance);
					break;

				case 2:
					System.out.print("Enter deposit amount: ");
					double deposit = sc.nextDouble();

					if (deposit > 0) {
						currentBalance += deposit;
						System.out.println("Amount deposited successfully");
						System.out.println("Updated Balance: " + currentBalance);
					} else {
						System.out.println("Invalid deposit amount");
					}
					break;

				case 3:
					System.out.print("Enter withdrawal amount: ");
					double withdraw = sc.nextDouble();

					if (withdraw <= 0) {
						System.out.println("Invalid withdrawal amount");
					} else if (withdraw <= currentBalance) {
						currentBalance -= withdraw;
						System.out.println("Please collect your cash");
						System.out.println("Updated Balance: " + currentBalance);
					} else {
						System.out.println("Insufficient Balance");
					}
					break;

				case 4:
					System.out.println("Thank you for using ATM");
					break;
				default:
					System.out.println("Invalid choice");
				}
			} while (currentChoice != 4);

			break;

		default:
			System.out.println("Invalid Account Type");
		}

		sc.close();
	}
}