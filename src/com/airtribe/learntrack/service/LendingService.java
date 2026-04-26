package com.airtribe.learntrack.service;
import java.util.*;

import com.airtribe.learntrack.entity.Book;
import com.airtribe.learntrack.entity.Lending;
import com.airtribe.learntrack.entity.Patron;
import com.airtribe.learntrack.util.IdGenerator;

public class LendingService {

	 private List<Lending> lendings = new ArrayList<>();

	    public void returnBook(Book book, Patron patron) {
	    	if (book == null || patron == null) {
	            System.out.println("Invalid data");
	            return;
	        }

	        book.setAvailable(true);
	        patron.returnBook(book);

	        System.out.println("Book returned successfully");
	    }
	    
	    public void checkout(Book book, Patron patron) {

	        if (book == null || patron == null) {
	            System.out.println("Invalid data");
	            return;
	        }

	        if (!book.isAvailable()) {
	            System.out.println("Book not available");
	            return;
	        }

	        book.setAvailable(false);
	        patron.borrowBook(book);

	        lendings.add(new Lending(IdGenerator.getId(),book,patron));

	        System.out.println("Book issued successfully");
	    }

}
