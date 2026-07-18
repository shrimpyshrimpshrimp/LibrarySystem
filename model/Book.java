package model;

import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private String publisher;
    private LocalDate publication_date;
    private String ISBN;
    private String category;
    private int quantity;
    private int available_quantity;

    public Book(String title, String author, String publisher, LocalDate publication_date, String ISBN, String category, int quantity, int available_quantity) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publication_date = publication_date;
        this.ISBN = ISBN;
        this.category = category;
        this.quantity = quantity;
        this.available_quantity = available_quantity;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
    
    public String getPublisher() {
        return publisher;
    }

    public LocalDate getPublicationDate() {
        return publication_date;
    }
    
    public String getISBN() {
        return ISBN;
    }

    public String getCategory() {
        return category;
    }
    
    public int getQuantity() {
        return quantity;
    }

    public int getAvailableQuantity() {
        return available_quantity;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    
    public void setPublicationDate(LocalDate publication_date) {
        this.publication_date = publication_date;
    }
    
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setAvailableQuantity(int available_quantity) {
        this.available_quantity = available_quantity;
    }
    
    public boolean isAvailable() {
        if (available_quantity > 0) {
            return true;
        }
        return false;
    }

    public void decreaseAvailable() {
        available_quantity--;
    }
    
    public void increaseAvailable() {
        available_quantity++;
    }
}