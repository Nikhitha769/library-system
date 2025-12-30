package library;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String BOOKS_FILE = "data/books.txt";
    private static final String MEMBERS_FILE = "data/members.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public void saveBooks(List<Book> books) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOKS_FILE))) {
            for (Book book : books) {
                writer.println(formatBookForFile(book));
            }
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }
    
    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        
        if (!file.exists()) {
            return books;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Book book = parseBookFromFile(line);
                if (book != null) {
                    books.add(book);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading books: " + e.getMessage());
        }
        
        return books;
    }
    
    public void saveMembers(List<Member> members) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member member : members) {
                writer.println(formatMemberForFile(member));
            }
        } catch (IOException e) {
            System.err.println("Error saving members: " + e.getMessage());
        }
    }
    
    public List<Member> loadMembers() {
        List<Member> members = new ArrayList<>();
        File file = new File(MEMBERS_FILE);
        
        if (!file.exists()) {
            return members;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(MEMBERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Member member = parseMemberFromFile(line);
                if (member != null) {
                    members.add(member);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading members: " + e.getMessage());
        }
        
        return members;
    }
    
    private String formatBookForFile(Book book) {
        StringBuilder sb = new StringBuilder();
        sb.append(book.getIsbn()).append("|");
        sb.append(book.getTitle()).append("|");
        sb.append(book.getAuthor()).append("|");
        sb.append(book.getYear()).append("|");
        sb.append(book.isAvailable()).append("|");
        sb.append(book.getBorrowedBy() != null ? book.getBorrowedBy() : "").append("|");
        sb.append(book.getDueDate() != null ? book.getDueDate().format(DATE_FORMATTER) : "").append("|");
        sb.append(book.getReservedBy() != null ? book.getReservedBy() : "").append("|");
        sb.append(book.getReservationDate() != null ? book.getReservationDate().format(DATE_FORMATTER) : "");
        return sb.toString();
    }
    
    private Book parseBookFromFile(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length < 4) return null;
            
            String isbn = parts[0];
            String title = parts[1];
            String author = parts[2];
            int year = Integer.parseInt(parts[3]);
            
            Book book = new Book(isbn, title, author, year);
            
            if (parts.length > 4) {
                book.setAvailable(Boolean.parseBoolean(parts[4]));
            }
            if (parts.length > 5 && !parts[5].isEmpty()) {
                book.setBorrowedBy(parts[5]);
            }
            if (parts.length > 6 && !parts[6].isEmpty()) {
                book.setDueDate(LocalDate.parse(parts[6], DATE_FORMATTER));
            }
            if (parts.length > 7 && !parts[7].isEmpty()) {
                book.setReservedBy(parts[7]);
            }
            if (parts.length > 8 && !parts[8].isEmpty()) {
                book.setReservationDate(LocalDate.parse(parts[8], DATE_FORMATTER));
            }
            
            return book;
        } catch (Exception e) {
            System.err.println("Error parsing book from file: " + line);
            return null;
        }
    }
    
    private String formatMemberForFile(Member member) {
        StringBuilder sb = new StringBuilder();
        sb.append(member.getId()).append("|");
        sb.append(member.getName()).append("|");
        sb.append(member.getEmail()).append("|");
        sb.append(member.getPhone()).append("|");
        sb.append(member.getFineAmount()).append("|");
        sb.append(String.join(",", member.getBorrowedBooks()));
        return sb.toString();
    }
    
    private Member parseMemberFromFile(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length < 4) return null;
            
            String id = parts[0];
            String name = parts[1];
            String email = parts[2];
            String phone = parts[3];
            
            Member member = new Member(id, name, email, phone);
            
            if (parts.length > 4) {
                member.setFineAmount(Double.parseDouble(parts[4]));
            }
            if (parts.length > 5 && !parts[5].isEmpty()) {
                String[] borrowedBooks = parts[5].split(",");
                for (String bookIsbn : borrowedBooks) {
                    if (!bookIsbn.isEmpty()) {
                        member.borrowBook(bookIsbn);
                    }
                }
            }
            
            return member;
        } catch (Exception e) {
            System.err.println("Error parsing member from file: " + line);
            return null;
        }
    }
    
    public void exportToCSV(List<Book> books, List<Member> members, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("data/" + filename))) {
            writer.println("=== BOOKS ===");
            writer.println("ISBN,Title,Author,Year,Available,BorrowedBy,DueDate");
            for (Book book : books) {
                writer.println(String.format("%s,%s,%s,%d,%s,%s,%s",
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getYear(),
                    book.isAvailable(),
                    book.getBorrowedBy() != null ? book.getBorrowedBy() : "",
                    book.getDueDate() != null ? book.getDueDate().format(DATE_FORMATTER) : ""
                ));
            }
            
            writer.println("\n=== MEMBERS ===");
            writer.println("ID,Name,Email,Phone,FineAmount,BorrowedBooks");
            for (Member member : members) {
                writer.println(String.format("%s,%s,%s,%s,%.2f,%s",
                    member.getId(),
                    member.getName(),
                    member.getEmail(),
                    member.getPhone(),
                    member.getFineAmount(),
                    String.join(";", member.getBorrowedBooks())
                ));
            }
            
            System.out.println("Data exported successfully to data/" + filename);
        } catch (IOException e) {
            System.err.println("Error exporting to CSV: " + e.getMessage());
        }
    }
}
