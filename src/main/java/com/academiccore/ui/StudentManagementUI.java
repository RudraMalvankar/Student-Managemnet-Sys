package com.academiccore.ui;

import com.academiccore.manager.StudentManager;
import com.academiccore.model.Student;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * StudentManagementUI provides a command-line interface for the student management system.
 */
public class StudentManagementUI {
    private StudentManager manager;
    private Scanner scanner;
    private boolean running;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public StudentManagementUI() {
        this.manager = new StudentManager();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    /**
     * Main application loop
     */
    public void run() {
        displayWelcome();
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            handleMenuChoice(choice);
        }
        close();
    }

    private void displayWelcome() {
        clearScreen();
        System.out.println("===================================================");
        System.out.println("   ACADEMIC CORE - STUDENT MANAGEMENT SYSTEM");
        System.out.println("            Professional Edition v1.0");
        System.out.println("===================================================");
        System.out.println();
    }

    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1.  Add New Student");
        System.out.println("2.  View All Students");
        System.out.println("3.  Search Student by ID");
        System.out.println("4.  Search Student by Name");
        System.out.println("5.  Update Student Information");
        System.out.println("6.  Delete Student");
        System.out.println("7.  View Students by Enrollment Status");
        System.out.println("8.  View High Achievers (GPA Filter)");
        System.out.println("9.  View System Statistics");
        System.out.println("10. Exit");
        System.out.println("-------------------");
        System.out.print("Enter your choice (1-10): ");
    }

    private int getUserChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                addNewStudent();
                break;
            case 2:
                viewAllStudents();
                break;
            case 3:
                searchStudentById();
                break;
            case 4:
                searchStudentByName();
                break;
            case 5:
                updateStudent();
                break;
            case 6:
                deleteStudent();
                break;
            case 7:
                viewByEnrollmentStatus();
                break;
            case 8:
                viewHighAchievers();
                break;
            case 9:
                viewStatistics();
                break;
            case 10:
                exitApplication();
                break;
            default:
                System.out.println("❌ Invalid choice. Please try again.");
        }
    }

    private void addNewStudent() {
        clearScreen();
        System.out.println("--- Add New Student ---");
        
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Phone Number (Format: 1234567890): ");
        String phoneNumber = scanner.nextLine();
        
        System.out.print("Date of Birth (yyyy-MM-dd): ");
        LocalDate dateOfBirth = parseDate(scanner.nextLine());
        if (dateOfBirth == null) {
            System.out.println("❌ Invalid date format.");
            return;
        }
        
        System.out.print("Address: ");
        String address = scanner.nextLine();
        
        System.out.print("Enrollment Status (Active/Inactive/Suspended): ");
        String enrollmentStatus = scanner.nextLine();
        
        System.out.print("GPA (0.0 - 4.0): ");
        double gpa;
        try {
            gpa = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid GPA format.");
            return;
        }

        if (manager.addStudent(firstName, lastName, email, phoneNumber, dateOfBirth, address, enrollmentStatus, gpa)) {
            System.out.println("[SUCCESS] Student added successfully!");
        } else {
            System.out.println("[FAILED] Failed to add student. Please check your input.");
        }
        pauseExecution();
    }

    private void viewAllStudents() {
        clearScreen();
        System.out.println("--- All Students ---");
        
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found in the system.");
        } else {
            System.out.println(String.format("Total Students: %d\n", students.size()));
            displayStudentTable(students);
        }
        pauseExecution();
    }

    private void searchStudentById() {
        clearScreen();
        System.out.println("--- Search Student by ID ---");
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        
        Student student = manager.findStudentById(studentId);
        if (student != null) {
            displayStudentDetails(student);
        } else {
            System.out.println("[ERROR] Student not found.");
        }
        pauseExecution();
    }

    private void searchStudentByName() {
        clearScreen();
        System.out.println("--- Search Student by Name ---");
        System.out.print("Enter Student Name (First or Last): ");
        String name = scanner.nextLine();
        
        List<Student> results = manager.searchByName(name);
        if (results.isEmpty()) {
            System.out.println("[ERROR] No students found with that name.");
        } else {
            System.out.println(String.format("Found %d student(s):\n", results.size()));
            displayStudentTable(results);
        }
        pauseExecution();
    }

    private void updateStudent() {
        clearScreen();
        System.out.println("--- Update Student ---");
        System.out.print("Enter Student ID to Update: ");
        String studentId = scanner.nextLine();
        
        Student student = manager.findStudentById(studentId);
        if (student == null) {
            System.out.println("❌ Student not found.");
            pauseExecution();
            return;
        }

        System.out.println("Enter new information (or press Enter to keep current value):\n");
        
        System.out.print("First Name [" + student.getFirstName() + "]: ");
        String firstName = getInputOrDefault(scanner.nextLine(), student.getFirstName());
        
        System.out.print("Last Name [" + student.getLastName() + "]: ");
        String lastName = getInputOrDefault(scanner.nextLine(), student.getLastName());
        
        System.out.print("Email [" + student.getEmail() + "]: ");
        String email = getInputOrDefault(scanner.nextLine(), student.getEmail());
        
        System.out.print("Phone Number [" + student.getPhoneNumber() + "]: ");
        String phoneNumber = getInputOrDefault(scanner.nextLine(), student.getPhoneNumber());
        
        System.out.print("Address [" + student.getAddress() + "]: ");
        String address = getInputOrDefault(scanner.nextLine(), student.getAddress());
        
        System.out.print("Enrollment Status [" + student.getEnrollmentStatus() + "]: ");
        String enrollmentStatus = getInputOrDefault(scanner.nextLine(), student.getEnrollmentStatus());
        
        System.out.print("GPA [" + student.getGpa() + "]: ");
        String gpaInput = scanner.nextLine();
        double gpa = gpaInput.isEmpty() ? student.getGpa() : Double.parseDouble(gpaInput);

        if (manager.updateStudent(studentId, firstName, lastName, email, phoneNumber, address, enrollmentStatus, gpa)) {
            System.out.println("[SUCCESS] Student updated successfully!");
        } else {
            System.out.println("[FAILED] Failed to update student.");
        }
        pauseExecution();
    }

    private void deleteStudent() {
        clearScreen();
        System.out.println("--- Delete Student ---");
        System.out.print("Enter Student ID to Delete: ");
        String studentId = scanner.nextLine();
        
        Student student = manager.findStudentById(studentId);
        if (student == null) {
            System.out.println("❌ Student not found.");
            pauseExecution();
            return;
        }

        System.out.println("\nStudent to be deleted:");
        displayStudentDetails(student);
        
        System.out.print("\nAre you sure you want to delete this student? (yes/no): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            if (manager.deleteStudent(studentId)) {
                System.out.println("[SUCCESS] Student deleted successfully!");
            } else {
                System.out.println("[FAILED] Failed to delete student.");
            }
        } else {
            System.out.println("[CANCELLED] Delete operation cancelled.");
        }
        pauseExecution();
    }

    private void viewByEnrollmentStatus() {
        clearScreen();
        System.out.println("--- Filter by Enrollment Status ---");
        System.out.print("Enter Enrollment Status (Active/Inactive/Suspended): ");
        String status = scanner.nextLine();
        
        List<Student> results = manager.searchByEnrollmentStatus(status);
        if (results.isEmpty()) {
            System.out.println("[ERROR] No students found with that status.");
        } else {
            System.out.println(String.format("Found %d student(s):\n", results.size()));
            displayStudentTable(results);
        }
        pauseExecution();
    }

    private void viewHighAchievers() {
        clearScreen();
        System.out.println("--- High Achievers Filter ---");
        System.out.print("Enter Minimum GPA: ");
        try {
            double minGpa = Double.parseDouble(scanner.nextLine());
            List<Student> results = manager.getStudentsByGpa(minGpa);
            
            if (results.isEmpty()) {
                System.out.println("[ERROR] No students found with that GPA threshold.");
            } else {
                System.out.println(String.format("Found %d student(s) with GPA >= %.2f:\n", results.size(), minGpa));
                displayStudentTable(results);
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid GPA format.");
        }
        pauseExecution();
    }

    private void viewStatistics() {
        clearScreen();
        System.out.println("--- System Statistics ---");
        
        Map<String, Object> stats = manager.getStatistics();
        System.out.println("Total Students: " + stats.get("totalStudents"));
        System.out.println("Average GPA: " + String.format("%.2f", stats.get("averageGpa")));
        System.out.println("Active Enrollment Count: " + stats.get("enrolledCount"));
        System.out.println("---");
        
        pauseExecution();
    }

    private void exitApplication() {
        System.out.println("\n[INFO] Thank you for using Academic Core!");
        System.out.println("[INFO] All data has been saved locally. Goodbye!");
        running = false;
    }

    private void displayStudentTable(List<Student> students) {
        System.out.println(String.format("%-12s %-15s %-15s %-25s %-15s %-10s", 
                "Student ID", "First Name", "Last Name", "Email", "Status", "GPA"));
        System.out.println("=".repeat(100));
        
        for (Student student : students) {
            System.out.println(String.format("%-12s %-15s %-15s %-25s %-15s %-10.2f",
                    student.getStudentId(),
                    student.getFirstName(),
                    student.getLastName(),
                    student.getEmail(),
                    student.getEnrollmentStatus(),
                    student.getGpa()));
        }
        System.out.println("=".repeat(100));
    }

    private void displayStudentDetails(Student student) {
        System.out.println("\n--- Student Details ---");
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Name: " + student.getFirstName() + " " + student.getLastName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Phone: " + student.getPhoneNumber());
        System.out.println("Date of Birth: " + student.getDateOfBirth());
        System.out.println("Address: " + student.getAddress());
        System.out.println("Enrollment Status: " + student.getEnrollmentStatus());
        System.out.println("GPA: " + String.format("%.2f", student.getGpa()));
        System.out.println("Enrollment Date: " + student.getEnrollmentDate());
        System.out.println("---");
    }

    private LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private String getInputOrDefault(String input, String defaultValue) {
        return input.isEmpty() ? defaultValue : input;
    }

    private void pauseExecution() {
        System.out.print("\n[Press Enter to continue...]");
        scanner.nextLine();
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void close() {
        scanner.close();
    }
}
