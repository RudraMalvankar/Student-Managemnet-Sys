package com.academiccore.manager;

import com.academiccore.model.Student;
import com.academiccore.persistence.DataPersistence;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentManager handles all business logic for student management.
 * Provides CRUD operations and search functionality.
 */
public class StudentManager {
    private List<Student> students;
    private static final String ID_PREFIX = "STU";

    public StudentManager() {
        this.students = DataPersistence.loadStudents();
    }

    /**
     * Adds a new student to the system
     * @param firstName First name of student
     * @param lastName Last name of student
     * @param email Email address
     * @param phoneNumber Phone number
     * @param dateOfBirth Date of birth
     * @param address Address
     * @param enrollmentStatus Enrollment status
     * @param gpa GPA
     * @return true if student was added successfully
     */
    public boolean addStudent(String firstName, String lastName, String email,
                             String phoneNumber, LocalDate dateOfBirth, String address,
                             String enrollmentStatus, double gpa) {
        if (!validateEmail(email) || !validatePhone(phoneNumber) || gpa < 0 || gpa > 4.0) {
            return false;
        }

        String studentId = generateStudentId();
        Student student = new Student(studentId, firstName, lastName, email,
                phoneNumber, dateOfBirth, address, enrollmentStatus, gpa, LocalDate.now());

        students.add(student);
        return DataPersistence.saveStudents(students);
    }

    /**
     * Updates an existing student's information
     * @param studentId ID of student to update
     * @param firstName Updated first name
     * @param lastName Updated last name
     * @param email Updated email
     * @param phoneNumber Updated phone number
     * @param address Updated address
     * @param enrollmentStatus Updated enrollment status
     * @param gpa Updated GPA
     * @return true if student was updated successfully
     */
    public boolean updateStudent(String studentId, String firstName, String lastName,
                                String email, String phoneNumber, String address,
                                String enrollmentStatus, double gpa) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }

        if (!validateEmail(email) || !validatePhone(phoneNumber) || gpa < 0 || gpa > 4.0) {
            return false;
        }

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setPhoneNumber(phoneNumber);
        student.setAddress(address);
        student.setEnrollmentStatus(enrollmentStatus);
        student.setGpa(gpa);

        return DataPersistence.saveStudents(students);
    }

    /**
     * Deletes a student from the system
     * @param studentId ID of student to delete
     * @return true if student was deleted successfully
     */
    public boolean deleteStudent(String studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }

        students.remove(student);
        return DataPersistence.saveStudents(students);
    }

    /**
     * Retrieves a student by ID
     * @param studentId ID to search for
     * @return Student object if found, null otherwise
     */
    public Student findStudentById(String studentId) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Searches for students by name (first or last)
     * @param name Name to search for
     * @return List of matching students
     */
    public List<Student> searchByName(String name) {
        String searchTerm = name.toLowerCase();
        return students.stream()
                .filter(s -> s.getFirstName().toLowerCase().contains(searchTerm) ||
                           s.getLastName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }

    /**
     * Searches for students by enrollment status
     * @param status Enrollment status to search for
     * @return List of matching students
     */
    public List<Student> searchByEnrollmentStatus(String status) {
        return students.stream()
                .filter(s -> s.getEnrollmentStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    /**
     * Retrieves all students with GPA above a certain threshold
     * @param minGpa Minimum GPA
     * @return List of matching students
     */
    public List<Student> getStudentsByGpa(double minGpa) {
        return students.stream()
                .filter(s -> s.getGpa() >= minGpa)
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves all students in the system
     * @return List of all students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Gets the total number of students
     * @return Number of students
     */
    public int getTotalStudents() {
        return students.size();
    }

    /**
     * Gets statistics about the student body
     * @return Statistics map
     */
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", students.size());
        stats.put("averageGpa", students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0));
        stats.put("enrolledCount", students.stream()
                .filter(s -> "Active".equalsIgnoreCase(s.getEnrollmentStatus()))
                .count());

        return stats;
    }

    /**
     * Validates email format
     * @param email Email to validate
     * @return true if email is valid
     */
    private boolean validateEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    /**
     * Validates phone number format
     * @param phone Phone number to validate
     * @return true if phone is valid
     */
    private boolean validatePhone(String phone) {
        return phone != null && phone.matches("^\\d{10}$|^\\d{3}-\\d{3}-\\d{4}$");
    }

    /**
     * Generates a unique student ID
     * @return Generated student ID
     */
    private String generateStudentId() {
        long timestamp = System.currentTimeMillis() % 1000000;
        return ID_PREFIX + String.format("%06d", timestamp);
    }
}
