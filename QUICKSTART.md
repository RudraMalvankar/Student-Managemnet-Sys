# QUICK START GUIDE - Academic Core Student Management System

## System Overview

**Academic Core** is a professional-grade, fully-functional student management system with:

- Complete CRUD operations (Create, Read, Update, Delete)
- Advanced search and filtering capabilities
- Real-time statistics and analytics
- Automatic local file storage (no database needed)
- Professional command-line interface
- Data validation and error handling
- Automatic backup and recovery

## How to Run

### Option 1: Windows (Easiest)

Simply double-click: `run.bat`

### Option 2: Linux/Mac

```bash
chmod +x run.sh
./run.sh
```

### Option 3: Manual Compilation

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

## Main Features

### 1. Add New Student

- First Name, Last Name
- Email, Phone Number
- Date of Birth
- Address
- Enrollment Status (Active/Inactive/Suspended)
- GPA (0.0 - 4.0 scale)
- Auto-generated unique Student ID
- Auto-recorded enrollment date

### 2. View All Students

- Display all students in formatted table
- Shows ID, Name, Email, Status, GPA

### 3. Search by ID

- Quick lookup using student ID
- Displays full student details

### 4. Search by Name

- Case-insensitive partial matching
- Search first or last name
- Returns all matching students

### 5. Update Student Records

- Modify any student information
- Keep or change any field
- Automatic validation

### 6. Delete Student

- Remove student with confirmation
- Prevents accidental deletion

### 7. Filter by Enrollment Status

- View Active students
- View Inactive students
- View Suspended students

### 8. High Achievers Filter

- Find students by minimum GPA
- Sorted by GPA (highest first)
- Great for identifying top performers

### 9. System Statistics

- Total student count
- Average GPA calculation
- Active enrollment count

## Project Structure

```
StudentAcademyManagementSystem/
├── src/main/java/com/academiccore/
│   ├── AcademicCoreApplication.java     [Entry Point]
│   ├── model/
│   │   └── Student.java                 [Data Model]
│   ├── manager/
│   │   └── StudentManager.java          [Business Logic]
│   ├── persistence/
│   │   └── DataPersistence.java         [File Storage]
│   └── ui/
│       └── StudentManagementUI.java     [User Interface]
├── bin/                                  [Compiled Classes]
├── data/                                 [Local Storage]
│   ├── students.dat                     [Student Records]
│   └── students_backup.dat              [Backup Copy]
├── pom.xml                              [Maven Config]
├── run.bat                              [Windows Launcher]
├── run.sh                               [Linux/Mac Launcher]
├── QUICKSTART.md                        [This File]
└── README.md                            [Full Documentation]
```

## Input Validation

The system validates all inputs:

| Field  | Format                     | Example                    |
| ------ | -------------------------- | -------------------------- |
| Email  | user@domain.com            | student@university.edu     |
| Phone  | 1234567890 OR 123-456-7890 | 5551234567 or 555-123-4567 |
| GPA    | 0.0 to 4.0                 | 3.85                       |
| Date   | yyyy-MM-dd                 | 2005-06-15                 |
| Status | Active/Inactive/Suspended  | Active                     |

## Data Storage

### Storage Format

- **Location**: `data/students.dat`
- **Format**: Java serialization (binary)
- **Backup**: `data/students_backup.dat`
- **Automatic**: Saves after every operation
- **Persistent**: Survives application restart

### File Size

- Approximately 500 bytes per student
- 10,000 students = ~5 MB

## Example Usage

### Add a Student

```
Menu: 1
First Name: John
Last Name: Doe
Email: john.doe@university.edu
Phone: 5551234567
Date of Birth: 2005-06-15
Address: 123 Main St, College Town, ST 12345
Enrollment Status: Active
GPA: 3.85

[SUCCESS] Student added successfully!
```

### Search by Name

```
Menu: 4
Name: John

Found 1 student(s):
STU123456     John            Doe             john.doe@university.edu   Active     3.85
```

### Get Statistics

```
Menu: 9

Total Students: 50
Average GPA: 3.42
Active Enrollment Count: 48
```

## Performance

| Operation   | Time Complexity | Notes            |
| ----------- | --------------- | ---------------- |
| Add Student | O(1)            | Append to list   |
| View All    | O(n)            | Linear scan      |
| Search ID   | O(n)            | Linear search    |
| Search Name | O(n)            | Linear search    |
| Update      | O(n)            | Find then modify |
| Delete      | O(n)            | Find then remove |

## Troubleshooting

### Issue: "javac is not recognized"

- **Solution**: Install Java Development Kit (JDK 11 or later)

### Issue: Data not saving

- **Solution**: Check write permissions on `data/` folder

### Issue: Compilation errors

- **Solution**: Ensure Java 11+ is installed and UTF-8 encoding is enabled

### Issue: Phone validation fails

- **Solution**: Use format `1234567890` (10 digits) or `123-456-7890`

### Issue: Email validation fails

- **Solution**: Use standard email format: `user@domain.com`

## Advanced Features

### Automatic Backups

- Every save creates a backup
- Restore option available in code
- Prevents data loss

### Input Validation

- Email format verification
- Phone number verification
- GPA range validation (0.0-4.0)
- Date format validation

### Search Capabilities

- Case-insensitive search
- Partial name matching
- Status filtering
- GPA filtering with sorting

### Statistics

- Total student count
- Average GPA calculation
- Active enrollment tracking

## Technical Details

### Technology Stack

- **Language**: Java 11+
- **Storage**: File-based serialization
- **UI**: Command-line interface
- **Build**: Maven (pom.xml included)

### Dependencies

- No external dependencies required
- Pure Java implementation

### Thread Safety

- Single-threaded design
- Suitable for educational use
- Can be extended for multi-user scenarios

## Next Steps

1. Run the application
2. Add some sample students
3. Try the search features
4. Explore filtering and statistics
5. Examine the code structure

## Support

For questions or issues:

1. Check the README.md for detailed documentation
2. Review the Java source code comments
3. Check the project structure

## System Requirements

- **Java**: Version 11 or higher
- **RAM**: Minimum 256 MB
- **Disk Space**: Minimal (< 100 MB)
- **OS**: Windows, Linux, macOS

## Professional Features

✓ Clean code architecture
✓ Professional naming conventions
✓ Comprehensive error handling
✓ Automatic data persistence
✓ Input validation
✓ Intuitive user interface
✓ Complete documentation
✓ Maven build configuration

---

**Academic Core v1.0.0** - Professional Student Management Excellence

Happy coding!
