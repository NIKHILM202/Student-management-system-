package com.nikhil.sms;

import com.nikhil.sms.dao.StudentDAO;
import com.nikhil.sms.model.Student;
import com.nikhil.sms.util.StudentValidator;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for using the system!");
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (IOException exception) {
                System.out.println("File storage error: " + exception.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("0. Exit");
    }

    private static void addStudent() throws IOException {
        Student student = readStudentDetails();
        if (student == null) return;
        System.out.println(studentDAO.addStudent(student)
                ? "Student added successfully. Student ID: " + student.getId()
                : "That email address is already registered.");
    }

    private static void viewAllStudents() throws IOException {
        List<Student> students = studentDAO.findAll();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printTableHeader();
        students.forEach(System.out::println);
    }

    private static void searchStudent() throws IOException {
        int id = readInt("Enter student ID: ");
        Student student = studentDAO.findById(id);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            printTableHeader();
            System.out.println(student);
        }
    }

    private static void updateStudent() throws IOException {
        int id = readInt("Enter student ID to update: ");
        if (studentDAO.findById(id) == null) {
            System.out.println("Student not found.");
            return;
        }
        Student details = readStudentDetails();
        if (details == null) return;
        Student updated = new Student(id, details.getName(), details.getEmail(),
                details.getCourse(), details.getAge());
        System.out.println(studentDAO.updateStudent(updated)
                ? "Student updated successfully."
                : "Update failed. The email may already belong to another student.");
    }

    private static void deleteStudent() throws IOException {
        int id = readInt("Enter student ID to delete: ");
        System.out.print("Are you sure? (yes/no): ");
        String confirmation = scanner.nextLine().trim();
        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Delete cancelled.");
            return;
        }
        System.out.println(studentDAO.deleteStudent(id)
                ? "Student deleted successfully." : "Student not found.");
    }

    private static Student readStudentDetails() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Course: ");
        String course = scanner.nextLine().trim();
        int age = readInt("Age: ");

        if (!StudentValidator.isValidName(name)
                || !StudentValidator.isValidEmail(email)
                || !StudentValidator.isValidCourse(course)
                || !StudentValidator.isValidAge(age)) {
            System.out.println("Invalid details. Check name, email, course and age (16-100).");
            return null;
        }
        return new Student(name, email, course, age);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static void printTableHeader() {
        System.out.printf("%-5s | %-20s | %-28s | %-20s | %s%n",
                "ID", "NAME", "EMAIL", "COURSE", "AGE");
        System.out.println("--------------------------------------------------------------------------------");
    }
}
