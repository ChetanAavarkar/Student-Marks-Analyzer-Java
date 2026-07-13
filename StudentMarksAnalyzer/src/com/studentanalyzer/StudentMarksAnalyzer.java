package com.studentanalyzer;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentMarksAnalyzer {
	
	//Method to get grade based on marks
	public static String getGrade(double mark) {
		if (mark >= 90) return "A";
		else if (mark >= 80) return "B";
		else if (mark >= 70) return "C";
		else if (mark >= 60) return "D";
		else return "F";
	}
	
	//Method to check if student passed
	public static boolean isPass(double mark) {
		return mark >= 40;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		ArrayList<String> studentNames = new ArrayList<>();
		ArrayList<Double> marks = new ArrayList<>();
		
		System.out.println(" STUDENT MARKS ANALYZER");
		System.out.println("=".repeat(40));
		
		System.out.println("Enter the number of students: ");
		int numStudents = sc.nextInt();
		sc.nextLine(); // consume newline
		
		for (int i = 0; i < numStudents; i++) {
			System.out.print("\nEnter name of student " + (i + 1) + ": ");
			String name = sc.nextLine().trim();
			studentNames.add(name);
			
			System.out.println("Enter marks for " + name + ": ");
			double mark = sc.nextDouble();
			marks.add(mark);
			sc.nextLine(); // consume newline
		}
		
		if (marks.isEmpty()) {
			System.out.println("No students entered.");
			sc.close();
			return;
		}
		
		//Calculate statistics
		double highest = marks.get(0);
		double lowest = marks.get(0);
		double sum = 0;
		
		for (double mark : marks) {
			if (mark > highest) highest = mark;
			if (mark < lowest) lowest = mark;
			sum += mark;
		}
		
		double average = sum / marks.size();
		
		//Display Analysis Results
		System.out.println("\n" + "=".repeat(40));
		System.out.println(" ANALYSIS RESULTS");
		System.out.println("=".repeat(40));
		System.out.printf("Highest Mark : %.2f\n", highest);
		System.out.printf("Lowest Mark : %.2f\n", lowest);
		System.out.printf("Average Mark : %.2f\n", average);
		
		//Count Pass and Fail
		int passed = 0;
		int failed = 0;
		for (double mark : marks) {
			if (isPass(mark)) passed++;
			else failed++;
		}
		
		System.out.println("\nPass/Fail Summary:");
		System.out.println("-".repeat(40));
		System.out.printf("Passed Students : %d\n", passed);
		System.out.printf("Failed Studnets : %d\n", failed);
		
		//Display All Students with Grades
		System.out.println("\n STUDENT DETAILS WITH GRADES:");
		System.out.println("-".repeat(40));
		System.out.printf("%-15s %-8s %-6s\n", "Student Name", "Marks", "Grade");
		System.out.println("-".repeat(40));
		
		for (int i = 0; i < marks.size(); i++) {
			System.out.printf("%-15s %-8.2f %-6s\n", studentNames.get(i), marks.get(i), getGrade(marks.get(i)));
		}

		System.out.println("\n SORTED STUDENT LISTS");
		System.out.println("=".repeat(40));

		ArrayList<Integer> indices = new ArrayList<>();
		for (int i = 0; i < marks.size(); i++) {
			indices.add(i);
		}

		//Sort Ascending
		indices.sort(Comparator.comparingDouble(i -> marks.get(i)));
		System.out.println("MARKS IN ASCENDING ORDER:");
		System.out.println("-".repeat(40));
		System.out.printf("%-15s %-8s %-6s\n", "Student Name", "Marks", "Grade");
		System.out.println("-".repeat(40));
		for (int idx : indices) {
			System.out.printf("%-15s %-8.2f %-6s\n", studentNames.get(idx), marks.get(idx), getGrade(marks.get(idx)));
		}

		//Sort Descending
		indices.sort(Comparator.comparingDouble(i -> marks.get(i)).reveresed());
		System.out.println("MARKS IN DESCENDING ORDER:");
		System.out.println("-".repeat(40));
		System.out.printf("%-15s %-8s %-6s\n", "Student Name", "Marks", "Grade");
		System.out.println("-".repeat(40));
		for (int idx : indices) {
			System.out.printf("%-15s %-8.2f %-6s\n", studentNames.get(idx), marks.get(idx), getGrade(marks.get(idx)));
		}
		
		//Students Above Average
		System.out.println("\nStudents who scored ABOVE AVERAGE:");
		System.out.println("-".repeat(40));
		boolean found = false;
		for (int i = 0; i < marks.size(); i++) {
			if (marks.get(i) > average) {
				System.out.printf("%-15s : %.2f\n", studentNames.get(i), marks.get(i));
				found = true;
			}
		}
		if (!found) {
			System.out.println("No student scored above the average.");
		}
		
		System.out.println("\n" + "=".repeat(40));
		System.out.println("SEARCH STUDENT MARKS");
		System.out.println("=".repeat(40));
		
		boolean continuesearch = true;
		while (continuesearch) {
			System.out.println("\nEnter student name to search (or 'exit' to quit): ");
			String searchname = sc.nextLine().trim();
			
			if (searchname.equalsIgnoreCase("exit")) {
				break;
			}
			
			boolean foundstudent = false;
			for (int i = 0; i < studentNames.size(); i++) {
				if (studentNames.get(i).equalsIgnoreCase(searchname)) {
					double mark = marks.get(i);
					System.out.println("\nStudent Found!");
					System.out.printf("Name : %s\n", studentNames.get(i));
					System.out.printf("Marks : %.2f\n", mark);
					System.out.printf("Grade : %s\n", getGrade(mark));
					System.out.printf("Status : %s\n", isPass(mark) ? "PASSED" : "FAILED");
					foundstudent = true;
					break;
				}
			}
			
			if (!foundstudent) {
				System.out.println("Student not found. Please check the name.");
			}
			
			System.out.println("\nSearch another student? (yes/no): ");
			String again = sc.nextLine().trim().toLowerCase();
			if (!again.equals("yes") && !again.equals("y")) {
				continuesearch = false;
			}
		}
		
		System.out.println("\nThank you for using StudentMarksAnalyzer!");
		sc.close();
	}
}
