package library;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static Library library;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        library = new Library();
        scanner = new Scanner(System.in);
        
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("Welcome to the Console-Based Library Management System!");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice", 1, 13);
            
            switch (choice) {
                case 1:
                    addNewBook();
                    break;
                case 2:
                    library.displayAllBooks();
                    break;
                case 3:
                    searchBooks();
                    break;
                case 4:
                    registerMember();
                    break;
                case 5:
                    borrowBook();
                    break;
                case 6:
                    returnBook();
                    break;
                case 7:
                    library.displayStatistics();
                    break;
                case 8:
                    library.calculateOverdueFines();
                    break;
                case 9:
                    exportData();
                    break;
                case 10:
                    reserveBook();
                    break;
                case 11:
                    cancelReservation();
                    break;
                case 12:
                    library.viewReservations();
                    break;
                case 13:
                    running = false;
                    System.out.println("Thank you for using the Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");
        System.out.println("1. Add New Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Books");
        System.out.println("4. Register Member");
        System.out.println("5. Borrow Book");
        System.out.println("6. Return Book");
        System.out.println("7. View Library Statistics");
        System.out.println("8. Calculate Overdue Fines");
        System.out.println("9. Export Data to CSV");
        System.out.println("10. Reserve Book");
        System.out.println("11. Cancel Reservation");
        System.out.println("12. View Reservations");
        System.out.println("13. Exit");
        System.out.println("=".repeat(50));
    }
    
    private static void addNewBook() {
        System.out.println("\n=== ADD NEW BOOK ===");
        
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        if (isbn.isEmpty()) {
            System.out.println("ISBN cannot be empty!");
            return;
        }
        
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }
        
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        
        if (author.isEmpty()) {
            System.out.println("Author cannot be empty!");
            return;
        }
        
        int year = getIntInput("Enter Publication Year", 1000, java.time.Year.now().getValue() + 1);
        
        Book book = new Book(isbn, title, author, year);
        library.addBook(book);
    }
    
    private static void searchBooks() {
        System.out.println("\n=== SEARCH BOOKS ===");
        System.out.print("Enter search keyword (title, author, or ISBN): ");
        String keyword = scanner.nextLine().trim();
        
        if (keyword.isEmpty()) {
            System.out.println("Search keyword cannot be empty!");
            return;
        }
        
        List<Book> results = library.searchBooks(keyword);
        
        if (results.isEmpty()) {
            System.out.println("No books found matching: " + keyword);
        } else {
            System.out.println("\n=== SEARCH RESULTS ===");
            System.out.println("Found " + results.size() + " books matching: " + keyword);
            System.out.println("-".repeat(80));
            
            for (int i = 0; i < results.size(); i++) {
                System.out.println((i + 1) + ". " + results.get(i));
            }
        }
    }
    
    private static void registerMember() {
        System.out.println("\n=== REGISTER MEMBER ===");
        
        System.out.print("Enter Member ID: ");
        String id = scanner.nextLine().trim();
        
        if (id.isEmpty()) {
            System.out.println("Member ID cannot be empty!");
            return;
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        
        if (email.isEmpty()) {
            System.out.println("Email cannot be empty!");
            return;
        }
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine().trim();
        
        if (phone.isEmpty()) {
            System.out.println("Phone cannot be empty!");
            return;
        }
        
        Member member = new Member(id, name, email, phone);
        library.registerMember(member);
    }
    
    private static void borrowBook() {
        System.out.println("\n=== BORROW BOOK ===");
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        if (isbn.isEmpty()) {
            System.out.println("ISBN cannot be empty!");
            return;
        }
        
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        
        if (memberId.isEmpty()) {
            System.out.println("Member ID cannot be empty!");
            return;
        }
        
        library.borrowBook(isbn, memberId);
    }
    
    private static void returnBook() {
        System.out.println("\n=== RETURN BOOK ===");
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        if (isbn.isEmpty()) {
            System.out.println("ISBN cannot be empty!");
            return;
        }
        
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        
        if (memberId.isEmpty()) {
            System.out.println("Member ID cannot be empty!");
            return;
        }
        
        library.returnBook(isbn, memberId);
    }
    
    private static void exportData() {
        System.out.println("\n=== EXPORT DATA ===");
        System.out.print("Enter filename (e.g., library_data.csv): ");
        String filename = scanner.nextLine().trim();
        
        if (filename.isEmpty()) {
            filename = "library_data.csv";
        }
        
        if (!filename.endsWith(".csv")) {
            filename += ".csv";
        }
        
        library.exportData(filename);
    }
    
    private static void reserveBook() {
        System.out.println("\n=== RESERVE BOOK ===");
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        if (isbn.isEmpty()) {
            System.out.println("ISBN cannot be empty!");
            return;
        }
        
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        
        if (memberId.isEmpty()) {
            System.out.println("Member ID cannot be empty!");
            return;
        }
        
        library.reserveBook(isbn, memberId);
    }
    
    private static void cancelReservation() {
        System.out.println("\n=== CANCEL RESERVATION ===");
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        if (isbn.isEmpty()) {
            System.out.println("ISBN cannot be empty!");
            return;
        }
        
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        
        if (memberId.isEmpty()) {
            System.out.println("Member ID cannot be empty!");
            return;
        }
        
        library.cancelReservation(isbn, memberId);
    }
    
    private static int getIntInput(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Please enter a value between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
