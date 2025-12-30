package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books;
    private List<Member> members;
    private FileHandler fileHandler;
    
    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.fileHandler = new FileHandler();
        loadData();
    }
    
    private void loadData() {
        books = fileHandler.loadBooks();
        members = fileHandler.loadMembers();
        System.out.println("Loaded " + books.size() + " books and " + members.size() + " members");
    }
    
    public void addBook(Book book) {
        if (findBookByIsbn(book.getIsbn()) != null) {
            System.out.println("Book with ISBN " + book.getIsbn() + " already exists!");
            return;
        }
        books.add(book);
        fileHandler.saveBooks(books);
        System.out.println("Book added successfully: " + book.getTitle());
    }
    
    public void removeBook(String isbn) {
        Book bookToRemove = findBookByIsbn(isbn);
        if (bookToRemove != null) {
            if (!bookToRemove.isAvailable()) {
                System.out.println("Cannot remove book: it is currently borrowed!");
                return;
            }
            books.remove(bookToRemove);
            fileHandler.saveBooks(books);
            System.out.println("Book removed successfully");
        } else {
            System.out.println("Book not found with ISBN: " + isbn);
        }
    }
    
    public Book findBookByIsbn(String isbn) {
        return books.stream()
            .filter(book -> book.getIsbn().equals(isbn))
            .findFirst()
            .orElse(null);
    }
    
    public List<Book> searchBooks(String keyword) {
        return books.stream()
            .filter(book -> book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                           book.getAuthor().toLowerCase().contains(keyword.toLowerCase()) ||
                           book.getIsbn().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
    }
    
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        
        System.out.println("\n=== ALL BOOKS ===");
        System.out.println("Total books: " + books.size());
        System.out.println("-".repeat(80));
        
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }
    
    public void displayAvailableBooks() {
        List<Book> availableBooks = books.stream()
            .filter(Book::isAvailable)
            .collect(Collectors.toList());
        
        if (availableBooks.isEmpty()) {
            System.out.println("No available books in the library.");
            return;
        }
        
        System.out.println("\n=== AVAILABLE BOOKS ===");
        System.out.println("Total available books: " + availableBooks.size());
        System.out.println("-".repeat(80));
        
        for (int i = 0; i < availableBooks.size(); i++) {
            System.out.println((i + 1) + ". " + availableBooks.get(i));
        }
    }
    
    public void registerMember(Member member) {
        if (findMemberById(member.getId()) != null) {
            System.out.println("Member with ID " + member.getId() + " already exists!");
            return;
        }
        members.add(member);
        fileHandler.saveMembers(members);
        System.out.println("Member registered successfully: " + member.getName());
    }
    
    public Member findMemberById(String id) {
        return members.stream()
            .filter(member -> member.getId().equals(id))
            .findFirst()
            .orElse(null);
    }
    
    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        
        System.out.println("\n=== ALL MEMBERS ===");
        System.out.println("Total members: " + members.size());
        System.out.println("-".repeat(80));
        
        for (int i = 0; i < members.size(); i++) {
            System.out.println((i + 1) + ". " + members.get(i));
        }
    }
    
    public void borrowBook(String isbn, String memberId) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        if (!book.isAvailable()) {
            System.out.println("Book is already borrowed!");
            return;
        }
        
        if (member.getBorrowedBooksCount() >= 5) {
            System.out.println("Member has reached the maximum borrowing limit (5 books)!");
            return;
        }
        
        if (member.getFineAmount() > 0) {
            System.out.println("Member has outstanding fines! Please pay fines first.");
            return;
        }
        
        book.setAvailable(false);
        book.setBorrowedBy(memberId);
        book.setDueDate(LocalDate.now().plusWeeks(2)); // 2 weeks loan period
        
        member.borrowBook(isbn);
        
        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);
        
        System.out.println("Book borrowed successfully!");
        System.out.println("Due date: " + book.getDueDate());
    }
    
    public void returnBook(String isbn, String memberId) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        if (book.isAvailable()) {
            System.out.println("Book is already available!");
            return;
        }
        
        if (!member.hasBorrowedBook(isbn)) {
            System.out.println("This member did not borrow this book!");
            return;
        }
        
        double fine = 0.0;
        if (book.isOverdue()) {
            long daysOverdue = LocalDate.now().toEpochDay() - book.getDueDate().toEpochDay();
            fine = daysOverdue * 0.50; // $0.50 per day
            member.addFine(fine);
            System.out.println("Book is overdue by " + daysOverdue + " days!");
            System.out.println("Fine applied: $" + String.format("%.2f", fine));
        }
        
        book.setAvailable(true);
        book.setBorrowedBy(null);
        book.setDueDate(null);
        
        member.returnBook(isbn);
        
        fileHandler.saveBooks(books);
        fileHandler.saveMembers(members);
        
        System.out.println("Book returned successfully!");
        if (fine > 0) {
            System.out.println("Total fine for this member: $" + String.format("%.2f", member.getFineAmount()));
        }
    }
    
    public void payFine(String memberId, double amount) {
        Member member = findMemberById(memberId);
        
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        
        member.payFine(amount);
        fileHandler.saveMembers(members);
        
        System.out.println("Payment processed: $" + String.format("%.2f", amount));
        System.out.println("Remaining fine: $" + String.format("%.2f", member.getFineAmount()));
    }
    
    public void calculateOverdueFines() {
        System.out.println("\n=== OVERDUE FINES CALCULATION ===");
        
        boolean foundOverdue = false;
        double totalFines = 0.0;
        
        for (Book book : books) {
            if (!book.isAvailable() && book.isOverdue()) {
                foundOverdue = true;
                long daysOverdue = java.time.LocalDate.now().toEpochDay() - book.getDueDate().toEpochDay();
                double fine = daysOverdue * 0.50; // $0.50 per day
                
                Member member = findMemberById(book.getBorrowedBy());
                String memberName = member != null ? member.getName() : "Unknown";
                
                System.out.println("Book: " + book.getTitle());
                System.out.println("  Borrowed by: " + memberName + " (" + book.getBorrowedBy() + ")");
                System.out.println("  Due date: " + book.getDueDate());
                System.out.println("  Days overdue: " + daysOverdue);
                System.out.println("  Fine: $" + String.format("%.2f", fine));
                System.out.println("  ---");
                
                totalFines += fine;
            }
        }
        
        if (!foundOverdue) {
            System.out.println("No overdue books found.");
        } else {
            System.out.println("Total overdue fines: $" + String.format("%.2f", totalFines));
        }
    }
    
    public void displayStatistics() {
        long availableBooks = books.stream()
            .filter(Book::isAvailable)
            .count();
        
        long borrowedBooks = books.size() - availableBooks;
        
        System.out.println("\n=== LIBRARY STATISTICS ===");
        System.out.println("Total Books: " + books.size());
        System.out.println("Available Books: " + availableBooks);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("Registered Members: " + members.size());
        
        if (borrowedBooks > 0) {
            long overdueBooks = books.stream()
                .filter(book -> !book.isAvailable() && book.isOverdue())
                .count();
            System.out.println("Overdue Books: " + overdueBooks);
        }
        
        double totalFines = members.stream()
            .mapToDouble(Member::getFineAmount)
            .sum();
        System.out.println("Total Outstanding Fines: $" + String.format("%.2f", totalFines));
        
        long activeMembers = members.stream()
            .filter(member -> member.getBorrowedBooksCount() > 0)
            .count();
        System.out.println("Active Members (with borrowed books): " + activeMembers);
        
        // Most popular books (most borrowed)
        System.out.println("\n=== BOOK POPULARITY ===");
        System.out.println("Top 5 Most Borrowed Books:");
        books.stream()
            .filter(book -> !book.isAvailable())
            .sorted((b1, b2) -> {
                Member m1 = findMemberById(b1.getBorrowedBy());
                Member m2 = findMemberById(b2.getBorrowedBy());
                return Integer.compare(m2 != null ? m2.getBorrowedBooksCount() : 0, 
                                      m1 != null ? m1.getBorrowedBooksCount() : 0);
            })
            .limit(5)
            .forEach(book -> System.out.println("  - " + book.getTitle() + " (Borrowed by: " + book.getBorrowedBy() + ")"));
        
        // Member statistics
        System.out.println("\n=== MEMBER STATISTICS ===");
        System.out.println("Members with fines: " + members.stream()
            .filter(member -> member.getFineAmount() > 0)
            .count());
        System.out.println("Average books per member: " + 
            String.format("%.1f", (double) borrowedBooks / Math.max(1, members.size())));
    }
    
    public void exportData(String filename) {
        fileHandler.exportToCSV(books, members, filename);
    }
    
    public void reserveBook(String isbn, String memberId) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        if (book.isReserved()) {
            System.out.println("Book is already reserved by: " + book.getReservedBy());
            return;
        }
        
        if (book.isAvailable()) {
            System.out.println("Book is available! You can borrow it directly instead of reserving.");
            return;
        }
        
        if (book.getBorrowedBy().equals(memberId)) {
            System.out.println("You have already borrowed this book!");
            return;
        }
        
        book.setReservedBy(memberId);
        book.setReservationDate(LocalDate.now());
        
        fileHandler.saveBooks(books);
        
        System.out.println("Book reserved successfully!");
        System.out.println("Book: " + book.getTitle());
        System.out.println("Reserved by: " + member.getName() + " (" + memberId + ")");
        System.out.println("Reservation date: " + book.getReservationDate());
    }
    
    public void cancelReservation(String isbn, String memberId) {
        Book book = findBookByIsbn(isbn);
        
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        if (!book.isReserved()) {
            System.out.println("Book is not reserved!");
            return;
        }
        
        if (!book.getReservedBy().equals(memberId)) {
            System.out.println("This reservation was made by another member!");
            return;
        }
        
        String reservedBy = book.getReservedBy();
        book.setReservedBy(null);
        book.setReservationDate(null);
        
        fileHandler.saveBooks(books);
        
        System.out.println("Reservation cancelled successfully!");
        System.out.println("Book: " + book.getTitle());
        System.out.println("Reservation by member " + reservedBy + " has been cancelled.");
    }
    
    public void viewReservations() {
        System.out.println("\n=== BOOK RESERVATIONS ===");
        
        List<Book> reservedBooks = books.stream()
            .filter(Book::isReserved)
            .collect(java.util.stream.Collectors.toList());
        
        if (reservedBooks.isEmpty()) {
            System.out.println("No books are currently reserved.");
            return;
        }
        
        System.out.println("Total reserved books: " + reservedBooks.size());
        System.out.println("-".repeat(80));
        
        for (int i = 0; i < reservedBooks.size(); i++) {
            Book book = reservedBooks.get(i);
            Member member = findMemberById(book.getReservedBy());
            String memberName = member != null ? member.getName() : "Unknown";
            
            System.out.println((i + 1) + ". " + book.getTitle());
            System.out.println("   ISBN: " + book.getIsbn());
            System.out.println("   Author: " + book.getAuthor());
            System.out.println("   Reserved by: " + memberName + " (" + book.getReservedBy() + ")");
            System.out.println("   Reservation date: " + book.getReservationDate());
            System.out.println("   Currently borrowed by: " + book.getBorrowedBy());
            System.out.println("   ---");
        }
    }
    
    public List<Book> getBooks() {
        return books;
    }
    
    public List<Member> getMembers() {
        return members;
    }
}
