# Library Management System - Deployment Guide

This guide provides instructions for deploying the Library Management System on Windows.

## Quick Start

**Option 1: Using Deploy Script (Recommended)**
```cmd
deployment\deploy.bat
deploy\run.bat
```

**Option 2: Using Build Script**
```cmd
deployment\build.bat
deploy\run.bat
```

**Option 3: Manual Compilation**
```cmd
javac -d bin src/main/java/library/*.java
cd deploy
java -cp bin library.Main
```

## Advanced Features

1. Calculate Overdue Fines - Automatic fine calculation ($0.50/day)
2. Enhanced Statistics - Comprehensive library analytics
3. Export to CSV - Data export functionality
4. Book Reservation System - Reserve unavailable books

## Menu Options

```
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add New Book
2. View All Books
3. Search Books
4. Register Member
5. Borrow Book
6. Return Book
7. View Library Statistics
8. Calculate Overdue Fines
9. Export Data to CSV
10. Reserve Book
11. Cancel Reservation
12. View Reservations
13. Exit
```

## Requirements

- Java Runtime Environment (JRE) 11 or higher
- Windows operating system

## Troubleshooting

1. Install Java 11 or higher if not found
2. Check PATH environment variable
3. Verify deploy/data/ directory exists
