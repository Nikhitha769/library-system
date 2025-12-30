package library;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Member implements Serializable {
    private String id;
    private String name;
    private String email;
    private String phone;
    private List<String> borrowedBooks;
    private double fineAmount;
    
    public Member(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.borrowedBooks = new ArrayList<>();
        this.fineAmount = 0.0;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }
    public double getFineAmount() { return fineAmount; }
    
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }
    
    public void borrowBook(String isbn) {
        if (!borrowedBooks.contains(isbn)) {
            borrowedBooks.add(isbn);
        }
    }
    
    public void returnBook(String isbn) {
        borrowedBooks.remove(isbn);
    }
    
    public boolean hasBorrowedBook(String isbn) {
        return borrowedBooks.contains(isbn);
    }
    
    public int getBorrowedBooksCount() {
        return borrowedBooks.size();
    }
    
    public void addFine(double amount) {
        this.fineAmount += amount;
    }
    
    public void payFine(double amount) {
        this.fineAmount = Math.max(0, this.fineAmount - amount);
    }
    
    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Email: %s | Phone: %s | Borrowed: %d | Fine: $%.2f",
            id, name, email, phone, borrowedBooks.size(), fineAmount);
    }
}
