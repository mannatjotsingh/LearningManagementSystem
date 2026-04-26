package com.airtribe.learntrack.entity;
import java.util.*;

import com.airtribe.learntrack.observer.Observer;
public class Patron  implements Observer{

	private int id;
    private String name;
    private String email;

    private Set<Book> borrowedBooks = new HashSet<>();
    private List<Book> history = new ArrayList<>();

    public Patron(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() { return id; }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        history.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public List<Book> getHistory() {
        return history;
    }
    @Override
    public void update(String message) {
        System.out.println("Notification to " + name + ": " + message);
    }
}
