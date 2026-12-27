package com.javaintroduction;

public class Student {
	// Instance variables
		int studentId;
		String studentName;
		String courseName;
		int marks;

		// Static variables
		static String collegeName;
		static String principalName;

		// Method to display student details
		void displayStudentDetails() {
			System.out.println("Student ID: " + studentId);
			System.out.println("Student Name: " + studentName);
			System.out.println("Course Name: " + courseName);
			System.out.println("Marks: " + marks);
			System.out.println("----------------------------");
		}

		// Method to display college details
		void displayCollegeDetails() {
			System.out.println("College Name: " + collegeName);
			 System.out.println("Principal Name: " + principalName);
			System.out.println("----------------------------");
		}

		// Method to change the principal name
		void changePrincipal() {
			principalName = "Dr. L V Narasimha Prasad.";
			System.out.println("Principal name updated successfully!");
			
		}

		public static void main(String[] args) {

			// Assign values to static variables
			collegeName = "IARE";
			principalName = "Sathwik";

			// Create two Student1 objects
			Student s1 = new Student();
			Student s2 = new Student();

			// Assign values to the first student
			s1.studentId = 1;
			s1.studentName = "Junaid";
			s1.courseName = "IT";
			s1.marks = 99;

			// Assign values to the second student
			s2.studentId = 2;
			s2.studentName = "Abhi";
			s2.courseName = "IT";
			s2.marks = 100;

			// Display first student details
			System.out.println("First Student Details");
			s1.displayStudentDetails();

			// Display second student details
			System.out.println("Second Student Details");
			s2.displayStudentDetails();

			// Display college details
			System.out.println("College Details");
			s1.displayCollegeDetails();

			// Change the principal name
			s1.changePrincipal();
			

			// updated principal name
			System.out.println("College Details");
			s1.displayCollegeDetails();

		}
	}
