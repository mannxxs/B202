package com.algorithmssolutions.sms;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Path DATA_FILE = Path.of("data", "students.txt");
    private static final Path BACKUP_FILE = Path.of("data", "students-backup.txt");

    private final Scanner scanner = new Scanner(System.in);
    private final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        loadAtStartup();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ", 1, 10);
            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> showAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 6 -> addMark();
                    case 7 -> showGrade();
                    case 8 -> academicReport();
                    case 9 -> saveRecords();
                    case 10 -> {
                        saveRecords();
                        running = false;
                        System.out.println("Thank you for using the Student Management System.");
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    private void loadAtStartup() {
        try {
            List<Student> loaded = FileHandler.load(DATA_FILE);
            for (Student student : loaded) {
                try { manager.addStudent(student); }
                catch (IllegalArgumentException ex) {
                    System.err.println("Skipped duplicate/invalid student: " + student.getId());
                }
            }
            System.out.println("Loaded " + loaded.size() + " record(s) from " + DATA_FILE);
        } catch (IOException ex) {
            System.out.println("Could not load records: " + ex.getMessage());
        }
    }

    private void printMenu() {
        System.out.println("==============================================");
        System.out.println("          STUDENT MANAGEMENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("1. Register new student");
        System.out.println("2. Display all students");
        System.out.println("3. Search student");
        System.out.println("4. Update student");
        System.out.println("5. Delete student");
        System.out.println("6. Add examination mark");
        System.out.println("7. Calculate/display grade");
        System.out.println("8. Display academic report");
        System.out.println("9. Save records");
        System.out.println("10. Exit");
        System.out.println("----------------------------------------------");
    }

    private void addStudent() {
        String id = readText("Student ID: ");
        String name = readText("Full name: ");
        String email = readText("Email: ");
        String course = readText("Course: ");
        manager.addStudent(new Student(id, name, email, course));
        System.out.println("Student registered successfully.");
    }

    private void showAllStudents() {
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) { System.out.println("No student records found."); return; }
        for (Student student : students) System.out.println(student.getSummary());
    }

    private void searchStudent() {
        Student student = manager.findStudent(readText("Enter student ID: "));
        if (student == null) System.out.println("Student not found.");
        else System.out.println(student.getSummary());
    }

    private void updateStudent() {
        String id = readText("Student ID to update: ");
        if (manager.findStudent(id) == null) { System.out.println("Student not found."); return; }
        String name = readText("New full name: ");
        String email = readText("New email: ");
        String course = readText("New course: ");
        manager.updateStudent(id, name, email, course);
        System.out.println("Student details updated.");
    }

    private void deleteStudent() {
        String id = readText("Student ID to delete: ");
        System.out.println(manager.deleteStudent(id) ? "Student deleted." : "Student not found.");
    }

    private void addMark() {
        String id = readText("Student ID: ");
        if (manager.findStudent(id) == null) { System.out.println("Student not found."); return; }
        double mark = readDouble("Mark (0-100): ", 0, 100);
        manager.addMark(id, mark);
        System.out.println("Mark added.");
    }

    private void showGrade() {
        Student student = manager.findStudent(readText("Student ID: "));
        if (student == null) { System.out.println("Student not found."); return; }
        System.out.printf("Average: %.2f | Grade: %s%n", student.getAverage(), student.getGrade());
    }

    private void academicReport() {
        Student student = manager.findStudent(readText("Student ID: "));
        if (student == null) { System.out.println("Student not found."); return; }
        System.out.println("\n--------------- ACADEMIC REPORT ---------------");
        System.out.println(student.getSummary());
        System.out.println("Marks: " + student.getMarks());
        System.out.println("Number of assessments: " + student.getMarks().size());
        System.out.println("-----------------------------------------------");
    }

    private void saveRecords() {
        try {
            FileHandler.save(DATA_FILE, manager.getAllStudents());
            System.out.println("Records saved to " + DATA_FILE);
        } catch (IOException ex) {
            System.out.println("Save failed: " + ex.getMessage());
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("This field cannot be empty.");
        return value;
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }

    private double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }
    }
}
