package com.airtribe.learntrack.service;
import java.util.*;

import com.airtribe.learntrack.entity.Book;

public class BookService {

	private Map<String, Book> books = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public Book getBook(String isbn) {
        return books.get(isbn);
    }

    public List<Book> searchByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                result.add(b);
            }
        }
        return result;
    }
    public List<Book> searchByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                result.add(b);
            }
        }
        return result;
    }
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        System.out.println("\n---------- BOOK LIST-----------");
        for (Book b : books.values()) {
            System.out.println(
                    b.getIsbn() + " | " +
                    b.getTitle() + " | " +
                    (b.isAvailable() ? "Available" : "Borrowed")
            );
        }
    }
    public Collection<Book> getAllBooks() {
        return books.values();
    }

	public Book searchByISBN(String isbn) {
		if (books.isEmpty()) {
            System.out.println("No books available");
            return null;
        }
		return books.get(isbn);
	}
}
