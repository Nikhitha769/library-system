# Console-Based Library Management System

A comprehensive Java console application for managing library operations including book tracking, member management, and borrowing system with file-based data persistence.

## 📋 Project Overview

This project implements a complete library management system using Object-Oriented Programming principles in Java. The system provides a command-line interface for librarians to manage books, members, and borrowing operations efficiently.

## 🚀 Features

### Core Functionality
- **Book Management**: Add, remove, search, and view books
- **Member Management**: Register members and track their borrowing history
- **Borrowing System**: Borrow and return books with due date tracking
- **Fine Calculation**: Automatic overdue fine calculation ($0.50 per day)
- **Data Persistence**: File-based storage using text files
- **Search Functionality**: Search books by title, author, or ISBN
- **Statistics**: Generate comprehensive library statistics
- **Data Export**: Export library data to CSV format

### Advanced Features
- Input validation and error handling
- Borrowing limits (5 books per member)
- Fine payment system
- Overdue book tracking
- Member activity monitoring

## 🛠️ Technical Requirements

- **Java Version**: Java 11 or higher
- **Build Tool**: Maven
- **Data Storage**: Text files (books.txt, members.txt)
- **Architecture**: Object-Oriented Design

## 📁 Project Structure

```
week3-library-system/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── library/
│   │           ├── Main.java          # Main application entry point
│   │           ├── Book.java          # Book entity class
│   │           ├── Member.java        # Member entity class
│   │           ├── Library.java       # Core library operations
│   │           └── FileHandler.java   # Data persistence handler
│   └── resources/
├── data/
│   ├── books.txt                      # Books data file
│   └── members.txt                    # Members data file
├── pom.xml                            # Maven configuration
├── README.md                          # Project documentation
└── .gitignore                         # Git ignore file
```

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Apache Maven (optional, for build management)

### Method 1: Using Maven (Recommended)

1. **Clone or download the project** to your local machine
2. **Navigate to the project directory**:
   ```bash
   cd week3-library-system
   ```

3. **Compile the project**:
   ```bash
   mvn compile
   ```

4. **Run the application**:
   ```bash
   mvn exec:java -Dexec.mainClass="library.Main"
   ```

### Method 2: Manual Compilation

1. **Navigate to the project directory**:
   ```bash
   cd week3-library-system
   ```

2. **Create output directory**:
   ```bash
   mkdir bin
   ```

3. **Compile all Java files**:
   ```bash
   javac -d bin src/main/java/library/*.java
   ```

4. **Run the application**:
   ```bash
   java -cp bin library.Main
   ```

## 📖 User Guide

### Main Menu Options

```
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add New Book
2. View All Books
3. View Available Books
4. Search Books
5. Remove Book
6. Register Member
7. View All Members
8. Borrow Book
9. Return Book
10. Pay Fines
11. View Library Statistics
12. Export Data to CSV
13. Exit
```

### Sample Operations

#### Adding a New Book
```
Enter ISBN: 9780134685991
Enter Title: Effective Java
Enter Author: Joshua Bloch
Enter Publication Year: 2018
```

#### Registering a Member
```
Enter Member ID: MEM001
Enter Name: John Doe
Enter Email: john.doe@email.com
Enter Phone: 555-0123
```

#### Borrowing a Book
```
Enter Book ISBN: 9780134685991
Enter Member ID: MEM001
```

## 📊 Sample Output

### Book Listing
```
=== ALL BOOKS ===
Total books: 3
--------------------------------------------------------------------------------
1. ISBN: 9780134685991 | Title: Effective Java | Author: Joshua Bloch | Year: 2018 | Available
2. ISBN: 9781617294945 | Title: Spring in Action | Author: Craig Walls | Year: 2020 | Borrowed by: MEM001
3. ISBN: 9781492052205 | Title: Fluent Python | Author: Luciano Ramalho | Year: 2021 | Available
```

### Library Statistics
```
=== LIBRARY STATISTICS ===
Total Books: 3
Available Books: 2
Borrowed Books: 1
Registered Members: 5
Overdue Books: 0
Total Outstanding Fines: $0.00
Active Members (with borrowed books): 1
```

## 🧪 Testing

### Running Tests
```bash
mvn test
```

### Test Coverage
The project includes comprehensive test cases for:
- Book operations (add, remove, search)
- Member management
- Borrowing and returning books
- Fine calculations
- Data persistence

## 🏗️ Architecture

### Class Design

#### Book Class
- **Properties**: ISBN, title, author, year, availability, borrowedBy, dueDate
- **Methods**: Getters/setters, overdue checking, toString formatting

#### Member Class
- **Properties**: ID, name, email, phone, borrowedBooks, fineAmount
- **Methods**: Borrow/return books, fine management, member information

#### Library Class
- **Properties**: Book collection, member collection, file handler
- **Methods**: Core library operations, statistics, data management

#### FileHandler Class
- **Responsibilities**: File I/O operations, data serialization/deserialization
- **Supported Formats**: Text files for storage, CSV for export

#### Main Class
- **Responsibilities**: User interface, input validation, menu navigation

### Design Patterns Used
- **Data Access Object (DAO)**: FileHandler for data persistence
- **Service Layer**: Library class for business logic
- **Entity Objects**: Book and Member classes
- **Controller**: Main class for user interaction

## 🔧 Configuration

### File Locations
- **Books Data**: `data/books.txt`
- **Members Data**: `data/members.txt`
- **CSV Exports**: `data/[filename].csv`

### Fine Calculation
- **Overdue Rate**: $0.50 per day
- **Loan Period**: 2 weeks (14 days)
- **Borrowing Limit**: 5 books per member

## 🐛 Troubleshooting

### Common Issues

1. **File Not Found Errors**
   - Ensure the `data` directory exists
   - Check file permissions for read/write access

2. **Compilation Errors**
   - Verify Java 11+ is installed
   - Check that all required files are in correct directories

3. **Data Loss**
   - Regular backups of `data/` directory recommended
   - Use CSV export for additional backup

### Error Handling
The system includes comprehensive error handling for:
- Invalid input formats
- File I/O operations
- Duplicate entries
- Business rule violations

## 📈 Performance Considerations

- **Memory Usage**: ArrayLists for in-memory storage
- **File Operations**: Buffered I/O for efficient file handling
- **Search Performance**: Linear search (suitable for small libraries)
- **Data Integrity**: Automatic file saving after each operation

## 🔮 Future Enhancements

- Database integration (MySQL/PostgreSQL)
- GUI interface using JavaFX
- Web-based interface
- Email notifications for due dates
- Advanced reporting features
- Multi-user support with authentication

## 📝 Development Notes

### Code Quality
- Clean, well-commented code
- Consistent naming conventions
- Proper error handling
- Input validation
- Modular design

### OOP Principles Applied
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: Serializable interface for data persistence
- **Polymorphism**: Method overriding in entity classes
- **Abstraction**: Clear separation of concerns

## 📄 License

This project is created for educational purposes as part of Java programming coursework.

## 👥 Author

Developed as a demonstration of Java programming concepts and Object-Oriented Programming principles.

---

**Note**: This project is designed for educational purposes and demonstrates fundamental Java programming concepts including OOP, file I/O, exception handling, and console application development.
