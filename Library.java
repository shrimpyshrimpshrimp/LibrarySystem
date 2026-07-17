import java.time.LocalDate;
import java.util.*;

import model.Book;
import model.Member;
import model.Log;

public class Library {
    private Map<String, Book> booksByISBN;
    private Map<String, Member> membersByID;
    private List<Log> logs;
    private Map<String, List<Log>> logsByMemberID;
    private Map<String, List<Log>> logsByISBN;

    public Library() {
        this.booksByISBN = new HashMap<>();
        this.membersByID = new HashMap<>();
        this.logs = new ArrayList<>();
        this.logsByMemberID = new HashMap<>();
        this.logsByISBN = new HashMap<>();
    }

    public void addBook(Book book) {
        booksByISBN.put(book.getISBN(), book);
    }

    public void addMember(Member member) {
        membersByID.put(member.getID(), member);
    }

    public void borrowBook(String isbn, String memberID) {
        Book book = booksByISBN.get(isbn);
        if (book == null) {
            throw new IllegalArgumentException("This book is not registered in the library.");
        }
        Member member = membersByID.get(memberID);
        if (member == null) {
            throw new IllegalArgumentException("This member is not registered in the library.");
        }
        if (!book.isAvailable()) {
            throw new IllegalStateException("This book is currently unavailable.");
        }
    
        book.decreaseAvailable();
        Log newLog = new Log(memberID, isbn);
        logs.add(newLog);
    
        if (!logsByMemberID.containsKey(memberID)) {
            logsByMemberID.put(memberID, new ArrayList<>());
        }
        logsByMemberID.get(memberID).add(newLog);
    
        if (!logsByISBN.containsKey(isbn)) {
            logsByISBN.put(isbn, new ArrayList<>());
        }
        logsByISBN.get(isbn).add(newLog);
    }

    


}
