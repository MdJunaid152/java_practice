package com.javaintroduction;

public class Execution_Order {

	// 1. Static block
	static {
		System.out.println("1. Static block executed");
		System.out.println();
	}

	// 2. Instance initialization block
	{
		System.out.println("2. Instance block executed");
	}

	// 3. Constructor
	Execution_Order() {
		System.out.println("3. Constructor executed");
		System.out.println();
	}

	// 4. Static method
	static void display() {
		System.out.println("4. Static method executed");
		System.out.println();
	}

	// 5. Instance method
	void show() {
		System.out.println("5. Instance method executed");
		System.out.println();
	}

	// Main method
	public static void main(String[] args) {

		System.out.println("Main method started");
		System.out.println();

		// Calling static method
		Execution_Order.display();

		// Creating first object
		System.out.println("Creating first object:");

		Execution_Order s1 = new Execution_Order();

		// Calling instance method
		s1.show();

		// Creating second object
		System.out.println("Creating second object:");

		Execution_Order s2 = new Execution_Order();

		// Calling instance method
		s2.show();

		System.out.println("Main method ended");
	}
}
