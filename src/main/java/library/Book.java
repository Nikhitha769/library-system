package library;

import java.io.Serializable;
import java.time.LocalDate;

public class Book implements Serializable {
    private String isbn;
    private String title;
    private String author;
    private int year;
    private boolean available;
    private String borrowedBy;
    private LocalDate dueDate;
    private String reservedBy;
    private LocalDate reservationDate;
    
    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
        this.borrowedBy = null;
        this.dueDate = null;
        this.reservedBy = null;
        this.reservationDate = null;
    }
    
    // Getters and setters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }
    
    public void setAvailable(boolean available) { 
        this.available = available; 
    }
    
    public String getBorrowedBy() { return borrowedBy; }
    public void setBorrowedBy(String borrowedBy) { 
        this.borrowedBy = borrowedBy; 
    }
    
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { 
        this.dueDate = dueDate; 
    }
    
    public String getReservedBy() { return reservedBy; }
    public void setReservedBy(String reservedBy) { 
        this.reservedBy = reservedBy; 
    }
    
    public LocalDate getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDate reservationDate) { 
        this.reservationDate = reservationDate; 
    }
    
    public boolean isReserved() {
        return reservedBy != null && !reservedBy.isEmpty();
    }
    
    public boolean isOverdue() {
        if (dueDate == null) return false;
        return LocalDate.now().isAfter(dueDate);
    }
    
    @Override
    public String toString() {
        String status;
        if (!available) {
            status = "Borrowed by: " + borrowedBy;
            if (dueDate != null) {
                status += " (Due: " + dueDate + ")";
            }
        } else if (isReserved()) {
            status = "Reserved by: " + reservedBy;
        } else {
            status = "Available";
        }
        
        return String.format("ISBN: %s | Title: %s | Author: %s | Year: %d | %s",
            isbn, title, author, year, status);
    }
}
