# How to Access & Run Academic Core

## Quick Navigation

### For GitHub Push (NEW):
**Run this first:**
```bash
./git_setup.bat
```
Or run git commands manually (see SETUP_AND_DEPLOYMENT.md)

### To Run the Application (IMMEDIATE):
**Windows:**
```bash
run.bat
```

**Linux/Mac:**
```bash
chmod +x run.sh
./run.sh
```

---

## Complete Access Guide

### 1️⃣ GitHub Access

#### Step A: Run the Git Setup Script
```bash
cd c:\Users\mypc\Desktop\shweta_Srushti\StudentAcademyManagementSystem
git_setup.bat
```

This script will:
✓ Initialize git repository
✓ Stage all files
✓ Create initial commit
✓ Set main branch
✓ Add GitHub remote
✓ Ask if you want to push

#### Step B: Authenticate with GitHub

**Option 1: Personal Access Token (Recommended)**
1. Go to: https://github.com/settings/tokens
2. Click "Generate new token (classic)"
3. Add a description: "Student Management System"
4. Check the "repo" checkbox
5. Click "Generate token"
6. Copy the token
7. When git asks for password during push: **paste the token**

**Option 2: GitHub CLI**
```bash
# Install from: https://cli.github.com/
gh auth login
# Follow the interactive prompts
```

**Option 3: SSH Keys**
```bash
# Generate SSH key
ssh-keygen -t rsa -b 4096 -C "your.email@example.com"

# Add to GitHub
# Go to: https://github.com/settings/keys
# Add the public key from ~/.ssh/id_rsa.pub
```

#### Step C: Verify Push Success
```bash
# Check that remote is configured
git remote -v

# See your commits
git log

# Verify on GitHub
# Visit: https://github.com/RudraMalvankar/Student-Managemnet-Sys
```

---

### 2️⃣ Running the Application

#### Method 1: Double-Click (Windows - Easiest)
1. Navigate to: `c:\Users\mypc\Desktop\shweta_Srushti\StudentAcademyManagementSystem`
2. Double-click: `run.bat`
3. Application launches automatically

#### Method 2: Terminal (Windows)
```bash
cd c:\Users\mypc\Desktop\shweta_Srushti\StudentAcademyManagementSystem
run.bat
```

#### Method 3: Terminal (Linux/Mac)
```bash
cd ~/Student-Managemnet-Sys
chmod +x run.sh
./run.sh
```

#### Method 4: Manual Compilation (Any OS)
```bash
cd src/main/java

# Windows PowerShell:
javac -encoding UTF-8 -d ..\..\..\bin `
    com\academiccore\*.java `
    com\academiccore\model\*.java `
    com\academiccore\manager\*.java `
    com\academiccore\persistence\*.java `
    com\academiccore\ui\*.java

# Linux/Mac:
javac -encoding UTF-8 -d ../../../bin \
    com/academiccore/*.java \
    com/academiccore/model/*.java \
    com/academiccore/manager/*.java \
    com/academiccore/persistence/*.java \
    com/academiccore/ui/*.java

# Then run:
cd ../../../bin
java -cp . com.academiccore.AcademicCoreApplication
```

---

## Using the Application

### Main Menu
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

### Example Workflow

#### Add a Student:
```
Choice: 1
First Name: Alice
Last Name: Johnson
Email: alice.johnson@university.edu
Phone: 5551234567
Date of Birth: 2004-08-22
Address: 456 Oak Avenue
Enrollment Status: Active
GPA: 3.92

[SUCCESS] Student added successfully!
```

#### View All Students:
```
Choice: 2

STU234567     Alice           Johnson         alice.johnson@university.edu   Active     3.92
STU234568     Bob             Smith           bob.smith@university.edu       Active     3.45
STU234569     Carol           Davis           carol.davis@university.edu     Inactive   3.78
```

#### Search by Name:
```
Choice: 4
Name: Johnson

Found 1 student(s):

STU234567     Alice           Johnson         alice.johnson@university.edu   Active     3.92
```

#### Get Statistics:
```
Choice: 9

Total Students: 3
Average GPA: 3.72
Active Enrollment Count: 2
```

#### Exit:
```
Choice: 10

[INFO] Thank you for using Academic Core!
[INFO] All data has been saved locally. Goodbye!
```

---

## Data Storage

### Where Data is Saved
**Location**: `data/students.dat`
**Backup**: `data/students_backup.dat`
**Format**: Binary (secure, efficient)

### Data Persistence
✓ Data is saved automatically after every operation
✓ Data survives application restart
✓ Backup created before each update
✓ Can restore from backup if needed

### Example Data Files
```
data/
├── students.dat          [Your student records]
└── students_backup.dat   [Previous version]
```

---

## Cloning from GitHub

Once pushed to GitHub, anyone can clone and run:

### For Others (After You Push)
```bash
# Clone the repository
git clone https://github.com/RudraMalvankar/Student-Managemnet-Sys.git

# Navigate to project
cd Student-Managemnet-Sys

# Run the application
# Windows:
run.bat

# Linux/Mac:
chmod +x run.sh
./run.sh
```

---

## File Structure

```
StudentAcademyManagementSystem/
│
├── run.bat                          [START HERE - Windows]
├── run.sh                           [START HERE - Linux/Mac]
├── git_setup.bat                    [For GitHub Push - Windows]
│
├── README.md                        [Full Documentation]
├── QUICKSTART.md                    [Quick Start Guide]
├── SETUP_AND_DEPLOYMENT.md          [Detailed Setup Guide]
├── ACCESS_AND_RUN.md               [This File]
├── PROJECT_DELIVERY.md              [Project Info]
│
├── src/main/java/com/academiccore/
│   ├── AcademicCoreApplication.java
│   ├── model/Student.java
│   ├── manager/StudentManager.java
│   ├── persistence/DataPersistence.java
│   └── ui/StudentManagementUI.java
│
├── bin/                             [Compiled Java classes (auto-created)]
├── data/                            [Student records (auto-created)]
├── pom.xml                          [Maven configuration]
└── .gitignore                       [Git ignore rules]
```

---

## Keyboard/Input Guide

### During Application Use

| Action | Keys | Purpose |
|--------|------|---------|
| Select Option | Type number + Enter | Navigate menu |
| Next Field | Enter | Move to next input |
| Edit Field | Clear text, retype | Change information |
| Confirm Delete | Type "yes" + Enter | Confirm deletion |
| Return to Menu | Press Enter | After viewing results |
| Exit | Choose 10 | Close application |

### For Terminal Commands

| Command | Purpose |
|---------|---------|
| `cd` | Change directory |
| `dir` | List files (Windows) |
| `ls` | List files (Linux/Mac) |
| `git status` | Check git status |
| `git log` | View commits |

---

## Troubleshooting

### Problem: "java: command not found"
**Solution:**
1. Install Java: https://www.oracle.com/java/technologies/downloads/
2. Add Java to PATH environment variable
3. Restart terminal/computer

### Problem: Application won't start
**Solution:**
1. Check if Java is installed: `java -version`
2. Try manual compilation (see Method 4 above)
3. Check file permissions: `ls -l run.bat`

### Problem: Git push fails
**Solution:**
1. Check authentication: `git config --list`
2. Use Personal Access Token instead of password
3. Verify remote: `git remote -v`
4. Try: `git push -u origin main` manually

### Problem: Data not saving
**Solution:**
1. Check folder permissions on `data/` directory
2. Ensure disk has free space
3. Check that `data/` folder exists

### Problem: Phone number validation fails
**Solution:**
Use one of these formats:
- `1234567890` (10 digits)
- `123-456-7890` (XXX-XXX-XXXX)

### Problem: Email validation fails
**Solution:**
Use standard email format:
- `user@domain.com`
- `john.doe@university.edu`

---

## Quick Command Reference

### Running Application
```bash
run.bat                    # Windows
./run.sh                   # Linux/Mac
```

### Git Commands
```bash
git_setup.bat              # Automated setup (Windows)
git status                 # Check repository status
git log                    # View commit history
git push origin main       # Push to GitHub
git pull origin main       # Pull from GitHub
```

### Java Compilation
```bash
javac -encoding UTF-8 -d bin com/academiccore/*/*.java
java -cp bin com.academiccore.AcademicCoreApplication
```

---

## System Requirements

✓ Java 11 or higher
✓ Git (for pushing to GitHub)
✓ 100 MB disk space
✓ 256 MB RAM
✓ Windows, Linux, or macOS

---

## Next Steps

1. **Run the application**: `run.bat` or `./run.sh`
2. **Test all features**: Try adding, searching, updating students
3. **Set up GitHub**: Run `git_setup.bat`
4. **Verify push**: Check GitHub repository
5. **Share with others**: Give them the GitHub link

---

## Support Documentation

- **README.md** - Complete technical documentation
- **QUICKSTART.md** - Quick start examples
- **SETUP_AND_DEPLOYMENT.md** - Detailed setup instructions
- **PROJECT_DELIVERY.md** - Project information

---

**GitHub Repository**: https://github.com/RudraMalvankar/Student-Managemnet-Sys

**Happy coding!** 🚀
