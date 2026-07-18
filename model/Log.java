package model;

import java.time.LocalDate;

public class Log {
    private String ID;
    private String ISBN;
    private LocalDate date_borrow;
    private LocalDate date_return;

    public Log (String ID, String ISBN) {
        this.ID = ID;
        this.ISBN = ISBN;
        this.date_borrow = LocalDate.now();
        this.date_return = null;
    }

    public Log (String ID, String ISBN, LocalDate date_borrow, LocalDate date_return) {
        this.ID = ID;
        this.ISBN = ISBN;
        this.date_borrow = date_borrow;
        this.date_return = date_return;
    }

    public String getID() {
        return ID;
    }

    public String getISBN() {
        return ISBN;
    }

    public LocalDate getDateBorrow() {
        return date_borrow;
    }

    public LocalDate getDateReturn() {
        return date_return;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void setDateBorrow(LocalDate date_borrow) {
        this.date_borrow = date_borrow;
    }

    public void setDateReturn(LocalDate date_return) {
        this.date_return = date_return;
    }

    public void markReturned() {
        this.date_return = LocalDate.now();
    }

    public boolean isReturned() {
        return date_return != null;
    }

    public boolean isOverdue() {
        if (isReturned()) {
            return false;
        }
        return LocalDate.now().isAfter(date_borrow.plusDays(14));
    }
}
