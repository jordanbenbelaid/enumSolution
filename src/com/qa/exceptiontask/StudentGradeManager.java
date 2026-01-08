package com.qa.exceptiontask;

import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentGradeManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            System.out.print("Enter grade (0-100): ");
            int grade = scanner.nextInt();

            checkGrade(grade);

            System.out.println("Student " + name + " has grade " + grade);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");

        } catch (InvalidGradeException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            scanner.close();
            System.out.println("Program finished.");
        }
    }

    public static void checkGrade(int grade) throws InvalidGradeException {
        if (grade < 0 || grade > 100) {
            throw new InvalidGradeException("Grade must be between 0 and 100.");
        }
    }
}
