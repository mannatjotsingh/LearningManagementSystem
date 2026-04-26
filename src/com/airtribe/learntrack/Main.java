package com.airtribe.learntrack;

import java.util.List;
import java.util.Scanner;

import com.airtribe.learntrack.entity.Book;
import com.airtribe.learntrack.entity.Patron;
import com.airtribe.learntrack.service.BookService;
import com.airtribe.learntrack.service.LendingService;
import com.airtribe.learntrack.service.PatronService;
import com.airtribe.learntrack.util.IdGenerator;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        LendingService lendingService = new LendingService();
        
        while(true) {
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Search Book by ISBN");
            System.out.println("5. Add Patron");
            System.out.println("6. Checkout Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
            case 1:
            	System.out.print("ISBN: ");
                String isbn = sc.nextLine();
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Author: ");
                String author = sc.nextLine();
                bookService.addBook(new Book(isbn, title, author, 2020));
                System.out.println("Book added");
                break;

            case 2:
            	bookService.displayAllBooks();
                break;

            case 3:
            	System.out.print("Enter title: ");
                String t = sc.nextLine();
                List<Book> list = bookService.searchByTitle(t);
                if(list.isEmpty()) {
                	System.out.println("This title book is not present");
                }
                list.forEach(b -> System.out.println("Book found with tile as "+b.getTitle()));
                break;

            case 4:
                System.out.print("Enter ISBN: ");
                String i = sc.nextLine();

                Book b = bookService.searchByISBN(i);
                System.out.println(b != null ? b.getTitle() : "Not found");
                break;

            case 5:
                patronService.addPatron(
                        new Patron(IdGenerator.getId(), "User", "mail")
                );
                System.out.println("Patron added");
                break;

            case 6:
                System.out.print("ISBN: ");
                String ci = sc.nextLine();
                System.out.print("Patron ID: ");
                int pid = sc.nextInt();

                lendingService.checkout(
                        bookService.searchByISBN(ci),
                        patronService.getPatron(pid)
                );
                break;
            case 7:
                System.out.print("ISBN: ");
                String ri = sc.nextLine();
                System.out.print("Patron ID: ");
                int rpid = sc.nextInt();

                lendingService.returnBook(
                        bookService.searchByISBN(ri),
                        patronService.getPatron(rpid)
                );
                break;

            case 8:
                return;

            default:
                System.out.println("Invalid option");
            }
        }
		 	

	}
}