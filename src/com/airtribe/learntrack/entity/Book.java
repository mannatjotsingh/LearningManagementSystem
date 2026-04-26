package com.airtribe.learntrack.entity;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.observer.Observer;

public class Book {

	private String isbn;
	private String title;
	private String author;
	private int year;
	private boolean available = true;
	private List<Observer> observers = new ArrayList<>();
	
	 public Book(String isbn, String title, String author, int year) {
	        this.isbn = isbn;
	        this.title = title;
	        this.author = author;
	        this.year = year;
	    }

	    public String getIsbn() { return isbn; }
	    public String getTitle() { return title; }
	    public String getAuthor() { return author; }
	    public boolean isAvailable() { return available; }

	    public void setAvailable(boolean available) {
	        this.available = available;
	        if (available) notifyObservers();
	    }

	    public void addObserver(Observer o) {
	        observers.add(o);
	    }

	    private void notifyObservers() {
	        for (Observer o : observers) {
	            o.update("Book available: " + title);
	        }
	    }
	}
