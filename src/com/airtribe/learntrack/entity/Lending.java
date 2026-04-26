package com.airtribe.learntrack.entity;
import java.time.LocalDate;
public class Lending {

	private int id;
    private Book book;
    private Patron patron;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public Lending(int id, Book book, Patron patron) {
        this.id = id;
        this.book = book;
        this.patron = patron;
        this.issueDate = LocalDate.now();
    }

    public void closeTransaction() {
        this.returnDate = LocalDate.now();
    }
}
