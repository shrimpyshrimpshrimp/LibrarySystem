import java.util.*;
import java.time.LocalDate;
import java.io.*;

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

    private void loadBooksfromFile(String filename) {
        try(BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line = br.readLine()) != null) {
                String[] elements = line.split(",");
                Book book = new Book(elements[0], elements[1], elements[2], LocalDate.parse(elements[3]), elements[4], elements[5], Integer.parseInt(elements[6]), Integer.parseInt(elements[7]));
                addBook(book);
            }
        } catch(IOException e) {
            System.out.println("Failed to load books: " + e.getMessage());
        }
    }

    private void loadMembersfromFile(String filename) {
        try(BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line = br.readLine()) != null) {
                String[] elements = line.split(",",-1);
                Member member = new Member(elements[0], elements[1], elements[2], elements[3]);
                addMember(member);
            }
        } catch(IOException e) {
            System.out.println("Failed to load members: " + e.getMessage());
        }
    }

    private void loadLogsfromFile(String filename) {
        try(BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line = br.readLine()) != null) {
                String[] elements = line.split(",", -1);

                if (!membersByID.containsKey(elements[0])) {
                    System.out.println("Warning: unknown ID in logs.csv: " + elements[0]);
                    continue;
                }
                if (!booksByISBN.containsKey(elements[1])) {
                    System.out.println("Warning: unknown ISBN in logs.csv: " + elements[1]);
                    continue;
                }

                LocalDate date_return = elements[3].isEmpty() ? null : LocalDate.parse(elements[3]);
                Log log = new Log(elements[0], elements[1], LocalDate.parse(elements[2]), date_return);

                logs.add(log);
                addLogToIndex(logsByID, elements[0], log);
                addLogToIndex(logsByISBN, elements[1], log);
            }
        } catch(IOException e) {
            System.out.println("Failed to load logs: " + e.getMessage());
        }
    }

    public void loadAll() {
        loadBooksfromFile("data/book.csv");
        loadMembersfromFile("data/member.csv");
        loadLogsfromFile("data/log.csv");
    }

    public List<Book> searchBooks(String keyword) {
        if (keyword.length() == 13 && keyword.matches("[0-9]+")) {
            Book book = booksByISBN.get(keyword);
            if (book == null) {
                return new ArrayList<>();
            }
            return List.of(book);
        }

        List<Book> result = new ArrayList<>();
        for (Book book : booksByISBN.values()) {
            if (book.getTitle().contains(keyword)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Log> searchLogsFromID(String id) {
        List<Log> result = new ArrayList<>();
        for (Log log : logsByID.getOrDefault(id, new ArrayList<>())) {
            if (!log.isReturned()) {
                result.add(log);
            }
        }
        return result;
    }

    public Book getBookFromISBN(String isbn) {
        return booksByISBN.get(isbn);
    }

    public void borrowBook(String isbn, String id) {
        Book book = booksByISBN.get(isbn);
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

    public Member tryUserLogin(String name, String id) {
        Member member = membersByID.get(id);
        if (member == null) {
            throw new IllegalArgumentException("This member is not registered in the library.");
        }

        if (!member.getName().equals(name)) {
            throw new IllegalArgumentException("Name and ID do not match.");
        }

        return member;
    }

    public Member getMemberFromID(String id) {
        return membersByID.get(id);
    }

    public List<Log> searchLogsFromISBN(String isbn) {
        List<Log> result = new ArrayList<>();
        for (Log log : logsByISBN.getOrDefault(isbn, new ArrayList<>())) {
            if (!log.isReturned()) {
                result.add(log);
            }
        }
        return result;
    }

    public List<Member> searchMembers(String keyword) {
        if (keyword.length() == 9 && keyword.matches("[0-9]+")) {
            Member member = membersByID.get(keyword);
            if (member == null) {
                return new ArrayList<>();
            }
            return List.of(member);
        }

        List<Member> result = new ArrayList<>();
        for (Member member : membersByID.values()) {
            if (member.getName().contains(keyword)) {
                result.add(member);
            }
        }
        return result;
    }

    private void saveBooksToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Book book : booksByISBN.values()) {
                pw.println(
                    book.getTitle() + "," +
                    book.getAuthor() + "," +
                    book.getPublisher() + "," +
                    book.getPublicationDate() + "," +
                    book.getISBN() + "," +
                    book.getCategory() + "," +
                    book.getQuantity() + "," +
                    book.getAvailableQuantity()
                );
            }
        } catch (IOException e) {
            System.out.println("Failed to save books: " + e.getMessage());
        }
    }

    private void saveMembersToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {

            for (Member member : membersByID.values()) {

                String phone =
                    member.getPhoneNumber() == null ? "" : member.getPhoneNumber();

                String email =
                    member.getEmail() == null ? "" : member.getEmail();

                pw.println(
                    member.getName() + "," +
                    member.getID() + "," +
                    phone + "," +
                    email
                );
            }

        } catch (IOException e) {
            System.out.println("Failed to save members: " + e.getMessage());
        }
    }

    private void saveLogsToFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {

            for (Log log : logs) {

                String returnDate =
                    log.getDateReturn() == null ? "" : log.getDateReturn().toString();

                pw.println(
                    log.getID() + "," +
                    log.getISBN() + "," +
                    log.getDateBorrow() + "," +
                    returnDate
                );
            }

        } catch (IOException e) {
            System.out.println("Failed to save logs: " + e.getMessage());
        }
    }

    public void saveAll() {
        saveBooksToFile("data/book.csv");
        saveMembersToFile("data/member.csv");
        saveLogsToFile("data/log.csv");
    }
}
