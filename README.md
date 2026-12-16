# Student Management System (B202 Advanced Programming)

A Java console application demonstrating object-oriented programming, collections,
input validation, file I/O, exception handling and a basic background thread.

## Requirements
- JDK 17 or later
- No third-party libraries or database required

## Compile and run

Open a terminal in the project root.

### Windows (PowerShell)
```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/com/algorithmssolutions/sms/*.java
java -cp out com.algorithmssolutions.sms.Main
```

### macOS / Linux
```bash
mkdir -p out
javac -d out src/com/algorithmssolutions/sms/*.java
java -cp out com.algorithmssolutions.sms.Main
```

The application creates `data/students.txt` when records are first saved.
Keep the working directory at the project root so the relative data path works.

## Features
1. Register student
2. List all students
3. Search by ID
4. Update student details
5. Delete student
6. Add marks (0–100)
7. Calculate average and grade
8. Display academic report
9. Save records
10. Save and exit

## Design map
- `Person`: abstract superclass; encapsulates ID, name and email.
- `Student`: extends `Person`, overrides `getSummary()`, and stores course/marks.
- `StudentOperations`: interface for CRUD operations.
- `StudentManager`: implements the interface and manages an `ArrayList<Student>`.
- `GradeCalculator`: centralises grade thresholds.
- `FileHandler`: reads/writes UTF-8 text records.
- `BackgroundTask`: `Runnable` implementation for a backup-thread demonstration.
- `Main`: console menu and user interaction.

## Grade policy
A: 90–100; B: 80–89.99; C: 70–79.99; D: 60–69.99;
E: 50–59.99; F: below 50. These are example thresholds, not an institutional
grading policy. Confirm and change them if your tutor specifies another scale.

## Concurrency note
`BackgroundTask` demonstrates implementing `Runnable`. To run a backup from
the menu, create a snapshot with `manager.getAllStudents()`, construct a
`Thread` with `new BackgroundTask(BACKUP_FILE, snapshot)`, then call `start()`.
The core menu uses synchronous saving so the user receives clear save feedback.

## Data format
Records are stored as pipe-separated fields; text fields are Base64-encoded to
preserve punctuation. The file starts with a comment/header line. Invalid rows
are skipped with a diagnostic message.

## Suggested manual tests
- Add two students and verify both appear in the list.
- Attempt to add a duplicate ID.
- Search for an existing and a missing ID.
- Update a student's email using an invalid address and verify rejection.
- Add marks at 0 and 100; try -1 and 101 and verify rejection.
- Check averages and grade boundaries.
- Save, close, restart, and confirm records reload.
- Edit a data row to make it malformed and verify the application skips it.
- Review the background-task class and run a backup thread as an extension.

## Limitations and future improvements
This is a local, single-user console application. It has no authentication,
database, role management, or audit trail. Future work could add automated unit
tests, stronger validation, database persistence, and a JavaFX interface.

## Academic submission
Use this project as a learning/reference implementation. Verify every class,
run the application yourself, adapt design choices you understand, and follow
your tutor's rules for AI assistance and disclosure. Do not claim tests or
features you have not personally verified.
