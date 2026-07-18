import java.time.LocalDate;
import java.util.*;

import model.Book;
import model.Member;
import model.Log;

public class Library {
    private Map<String, Book> booksByISBN;
    private Map<String, Member> membersByID;
    private List<Log> logs;
    private Map<String, List<Log>> logsByID;
    private Map<String, List<Log>> logsByISBN;

    public Library() {
        this.booksByISBN = new HashMap<>();
        this.membersByID = new HashMap<>();
        this.logs = new ArrayList<>();
        this.logsByID = new HashMap<>();
        this.logsByISBN = new HashMap<>();
    }

    public void addBook(Book book) {
        booksByISBN.put(book.getISBN(), book);
    }

    public void addMember(Member member) {
        membersByID.put(member.getID(), member);
    }

    private void addLogToIndex(Map<String, List<Log>> index, String key, Log log) {
        if (!index.containsKey(key)) {
            index.put(key, new ArrayList<>());
        }
        index.get(key).add(log);
    }

    public void borrowBook(String isbn, String id) {
        Book book = booksByISBN.get(isbn);
        if (book == null) {
            throw new IllegalArgumentException("This book is not registered in the library.");
        }
        Member member = membersByID.get(id);
        if (member == null) {
            throw new IllegalArgumentException("This member is not registered in the library.");
        }
        if (!book.isAvailable()) {
            throw new IllegalStateException("This book is currently unavailable.");
        }
    
        book.decreaseAvailable();
        Log newLog = new Log(id, isbn);
        logs.add(newLog);
    
        addLogToIndex(logsByID, id, newLog);
        addLogToIndex(logsByISBN, isbn, newLog);
    }

    public void returnBook(String isbn, String id) {
        Book book = booksByISBN.get(isbn);
        if (book == null) {
            throw new IllegalArgumentException("This book is not registered in the library.");
        }
        Member member = membersByID.get(id);
        if (member == null) {
            throw new IllegalArgumentException("This member is not registered in the library.");
        }

        List<Log> candidateLogs = logsByISBN.get(isbn);
        Log targetLog = null;

        if (candidateLogs!=null) {
            for (Log log : candidateLogs) {
                if (log.getID().equals(id) && !log.isReturned()) {
                    targetLog = log;
                    break;
                }
            }
        }

        if (targetLog == null) {
            throw new IllegalStateException("No active loan found for this book and member.");
        }

        targetLog.markReturned();
        book.increaseAvailable();

        
    }

}
