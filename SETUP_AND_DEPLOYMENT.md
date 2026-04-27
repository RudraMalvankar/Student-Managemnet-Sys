# Setup, Deployment & Access Guide

## GitHub Push Instructions

### Step 1: Configure Git (First Time Only)

```bash
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

### Step 2: Initialize Repository

```bash
cd c:\Users\mypc\Desktop\shweta_Srushti\StudentAcademyManagementSystem
git init
```

### Step 3: Add Files to Git

```bash
git add .
```

### Step 4: Create First Commit

```bash
git commit -m "Initial commit: Add Academic Core Student Management System"
```

### Step 5: Set Main Branch (if needed)

```bash
git branch -M main
```

### Step 6: Add Remote Repository

```bash
git remote add origin https://github.com/RudraMalvankar/Student-Managemnet-Sys.git
```

### Step 7: Authenticate with GitHub

Before pushing, you need to authenticate. Use one of these methods:

#### Option A: Personal Access Token (Recommended)

1. Go to GitHub Settings → Developer settings → Personal access tokens
2. Generate a new token with `repo` scope
3. When git prompts for password, paste the token instead

#### Option B: GitHub CLI

```bash
gh auth login
# Follow the prompts to authenticate
```

### Step 8: Push to GitHub

```bash
git push -u origin main
```

---

## How to Run the Project

### Quick Start (Recommended)

#### Windows:

```bash
cd c:\Users\mypc\Desktop\shweta_Srushti\StudentAcademyManagementSystem
run.bat
```

#### Linux/Mac:

```bash
cd ~/Student-Managemnet-Sys  # or your cloned location
chmod +x run.sh
./run.sh
```

### Manual Compilation & Execution

#### Windows PowerShell:

```powershell
cd c:\Users\mypc\Desktop\shweta_Srushti\StudentAcademyManagementSystem\src\main\java
javac -encoding UTF-8 -d ..\..\..\bin `
    com\academiccore\*.java `
    com\academiccore\model\*.java `
    com\academiccore\manager\*.java `
    com\academiccore\persistence\*.java `
    com\academiccore\ui\*.java

cd ..\..\..\bin
java -cp . com.academiccore.AcademicCoreApplication
```

#### Linux/Mac:

```bash
cd src/main/java
javac -encoding UTF-8 -d ../../../bin \
    com/academiccore/*.java \
    com/academiccore/model/*.java \
    com/academiccore/manager/*.java \
    com/academiccore/persistence/*.java \
    com/academiccore/ui/*.java

cd ../../../bin
java -cp . com.academiccore.AcademicCoreApplication
```

### Using Maven (If Maven is installed)

```bash
cd StudentAcademyManagementSystem
mvn clean compile
mvn exec:java -Dexec.mainClass="com.academiccore.AcademicCoreApplication"
```

Or create a JAR:

```bash
mvn clean package
java -jar target/AcademicCore-1.0.0.jar
```

---

## How to Access the Application

### Main Menu Options

Once the application starts, you'll see a main menu with 10 options:

```
--- Main Menu ---
1.  Add New Student
2.  View All Students
3.  Search Student by ID
4.  Search Student by Name
5.  Update Student Information
6.  Delete Student
7.  View Students by Enrollment Status
8.  View High Achievers (GPA Filter)
9.  View System Statistics
10. Exit
-------------------
Enter your choice (1-10):
```

### Menu Navigation

**All operations are interactive and prompt you for input.**

#### 1. Add New Student

- Enter first name, last name, email, phone
- Enter date of birth (format: yyyy-MM-dd)
- Enter address
- Enter enrollment status (Active/Inactive/Suspended)
- Enter GPA (0.0 - 4.0)
- Auto-generated student ID is created

#### 2. View All Students

- Displays table of all students
- Shows: Student ID, Name, Email, Status, GPA
- Press Enter to return to menu

#### 3. Search Student by ID

- Enter the student ID (format: STU######)
- Shows complete student details if found
- Returns to menu

#### 4. Search Student by Name

- Enter first or last name (partial search supported)
- Case-insensitive matching
- Displays all matching students

#### 5. Update Student Information

- Enter student ID to update
- Press Enter to keep current values
- Modify any field you want
- Changes are saved immediately

#### 6. Delete Student

- Enter student ID
- Shows student details before deletion
- Requires confirmation (yes/no)
- Deletes after confirmation

#### 7. View Students by Enrollment Status

- Enter status: Active, Inactive, or Suspended
- Shows all students with that status

#### 8. View High Achievers (GPA Filter)

- Enter minimum GPA (e.g., 3.5)
- Shows students with GPA >= threshold
- Sorted by GPA (highest first)

#### 9. View System Statistics

- Total number of students
- Average GPA
- Active enrollment count

#### 10. Exit

- Saves all data
- Closes the application

---

## Data Storage Details

### Where Data is Stored

- **Location**: `data/students.dat` (binary file)
- **Backup**: `data/students_backup.dat`
- **Automatic**: Data is saved after every operation
- **Persistent**: Data survives application restart

### Data Format

- Binary serialization (efficient, secure)
- ~500 bytes per student
- Platform-independent

---

## System Requirements

### Minimum Requirements

- **Java**: Java 11 or higher
- **RAM**: 256 MB
- **Disk Space**: 100 MB
- **OS**: Windows, Linux, or macOS

### To Check Your Java Version

```bash
java -version
```

### To Install Java

Visit: https://www.oracle.com/java/technologies/downloads/

---

## Clone & Run from GitHub

Once you push to GitHub, others can clone and run:

```bash
# Clone the repository
git clone https://github.com/RudraMalvankar/Student-Managemnet-Sys.git

# Navigate to the project
cd Student-Managemnet-Sys

# Run the application (Windows)
run.bat

# Run the application (Linux/Mac)
chmod +x run.sh
./run.sh
```

---

## Troubleshooting

### Issue: "java" command not found

**Solution**: Install Java Development Kit (JDK 11+) or add it to PATH

### Issue: "javac" command not found

**Solution**: Install JDK (not just JRE). Ensure JAVA_HOME is set correctly

### Issue: Compilation fails with encoding errors

**Solution**: Use `-encoding UTF-8` flag (included in run scripts)

### Issue: Data not saving

**Solution**: Check that `data/` directory has write permissions

### Issue: "git" command not found

**Solution**: Install Git from https://git-scm.com/

### Issue: Authentication fails when pushing

**Solution**:

1. Use Personal Access Token instead of password
2. Or use GitHub CLI with `gh auth login`

### Issue: "Permission denied" on run.sh

**Solution**: Run `chmod +x run.sh` first

---

## Input Validation Rules

| Field  | Format                    | Valid Example              | Invalid Example |
| ------ | ------------------------- | -------------------------- | --------------- |
| Email  | user@domain               | john@uni.edu               | john.com        |
| Phone  | 10 digits or XXX-XXX-XXXX | 5551234567 or 555-123-4567 | 123456          |
| GPA    | 0.0 to 4.0                | 3.85                       | 5.0 or -1       |
| Date   | yyyy-MM-dd                | 2005-06-15                 | 06/15/2005      |
| Name   | Any text                  | John Doe                   | (empty)         |
| Status | Active/Inactive/Suspended | Active                     | Graduated       |

---

## Project Structure Overview

```
StudentAcademyManagementSystem/
├── src/main/java/com/academiccore/
│   ├── AcademicCoreApplication.java      [Main Entry Point]
│   ├── model/Student.java                [Data Model]
│   ├── manager/StudentManager.java       [Business Logic]
│   ├── persistence/DataPersistence.java  [File Storage]
│   └── ui/StudentManagementUI.java       [User Interface]
├── bin/                                   [Compiled Classes]
├── data/                                  [Local Data Storage]
├── pom.xml                               [Maven Config]
├── run.bat                               [Windows Launcher]
├── run.sh                                [Linux/Mac Launcher]
├── .gitignore                            [Git Config]
├── README.md                             [Full Documentation]
├── QUICKSTART.md                         [Quick Guide]
├── PROJECT_DELIVERY.md                   [Delivery Info]
└── SETUP_AND_DEPLOYMENT.md              [This File]
```

---

## Git Commands Reference

```bash
# Check status
git status

# View commit history
git log

# View changes before committing
git diff

# Update from remote
git pull origin main

# Create a new branch
git checkout -b feature-name

# Switch branches
git checkout main

# Merge a branch
git merge feature-name

# Push changes
git push origin main
```

---

## Performance Notes

- **Add Student**: O(1) - Instant
- **Search by ID**: O(n) - Linear time
- **Search by Name**: O(n) - Linear time
- **Load 10,000 students**: < 500ms on modern systems
- **File size for 10,000 students**: ~5 MB

---

## Next Steps

1. **Authenticate with GitHub** (if you haven't already)
2. **Run the git commands** in order from the GitHub Push Instructions section
3. **Test the application** locally first
4. **Push to GitHub** when ready
5. **Share the GitHub link** with others

---

## Support Resources

- **Java Documentation**: https://docs.oracle.com/javase/11/
- **Git Documentation**: https://git-scm.com/doc
- **GitHub Help**: https://docs.github.com

---

**For detailed application documentation, see README.md**
**For quick start guide, see QUICKSTART.md**

Happy coding! 🚀
