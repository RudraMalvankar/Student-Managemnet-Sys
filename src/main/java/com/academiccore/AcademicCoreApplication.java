package com.academiccore;

import com.academiccore.ui.StudentManagementUI;

/**
 * Main entry point for the Academic Core Student Management System.
 * Launches the student management application.
 */
public class AcademicCoreApplication {
    public static void main(String[] args) {
        StudentManagementUI ui = new StudentManagementUI();
        ui.run();
    }
}
