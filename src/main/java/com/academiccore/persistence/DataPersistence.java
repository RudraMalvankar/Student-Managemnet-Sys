package com.academiccore.persistence;

import com.academiccore.model.Student;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DataPersistence class handles local file storage and retrieval of student data.
 * Uses Java serialization for efficient storage.
 */
public class DataPersistence {
    private static final String DATA_FILE = "data/students.dat";
    private static final String BACKUP_FILE = "data/students_backup.dat";

    static {
        new File("data").mkdirs();
    }

    /**
     * Saves the list of students to a local file
     * @param students List of students to save
     * @return true if save was successful, false otherwise
     */
    public static boolean saveStudents(List<Student> students) {
        try {
            // Create backup before saving
            File dataFile = new File(DATA_FILE);
            if (dataFile.exists()) {
                FileInputStream fis = new FileInputStream(DATA_FILE);
                FileOutputStream fos = new FileOutputStream(BACKUP_FILE);
                byte[] buffer = new byte[1024];
                int length;
                while ((length = fis.read(buffer)) > 0) {
                    fos.write(buffer, 0, length);
                }
                fis.close();
                fos.close();
            }

            // Save current data
            FileOutputStream fos = new FileOutputStream(DATA_FILE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(students);
            oos.close();
            fos.close();
            return true;
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
            return false;
        }
    }

    /**
     * Loads the list of students from the local file
     * @return List of students, or empty list if file doesn't exist
     */
    public static List<Student> loadStudents() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try {
            FileInputStream fis = new FileInputStream(DATA_FILE);
            ObjectInputStream ois = new ObjectInputStream(fis);
            @SuppressWarnings("unchecked")
            List<Student> students = (List<Student>) ois.readObject();
            ois.close();
            fis.close();
            return students;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Checks if data file exists
     * @return true if data file exists, false otherwise
     */
    public static boolean dataFileExists() {
        return new File(DATA_FILE).exists();
    }

    /**
     * Clears all student data
     * @return true if successful, false otherwise
     */
    public static boolean clearData() {
        try {
            return new File(DATA_FILE).delete();
        } catch (Exception e) {
            System.err.println("Error clearing data: " + e.getMessage());
            return false;
        }
    }

    /**
     * Restores from backup file
     * @return true if restoration was successful, false otherwise
     */
    public static boolean restoreFromBackup() {
        try {
            File backupFile = new File(BACKUP_FILE);
            if (!backupFile.exists()) {
                System.err.println("Backup file does not exist");
                return false;
            }

            FileInputStream fis = new FileInputStream(BACKUP_FILE);
            FileOutputStream fos = new FileOutputStream(DATA_FILE);
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }
            fis.close();
            fos.close();
            return true;
        } catch (IOException e) {
            System.err.println("Error restoring from backup: " + e.getMessage());
            return false;
        }
    }
}
