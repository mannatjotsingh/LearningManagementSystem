#  Library Management System (Java)

##  Overview

This is a console-based Library Management System built using Core Java.
It allows librarians to manage books, patrons, and lending operations efficiently.

The project demonstrates strong understanding of:

* Object-Oriented Programming (OOP)
* SOLID principles
* Design Patterns (Strategy & Observer)
* Java Collections

---

##  Features

###  Book Management

* Add new books
* View all books
* Search books by:

  * Title
  * ISBN
* Track availability (available / borrowed)

###  Patron Management

* Add patrons
* Track borrowed books
* Maintain borrowing history

###  Lending Process

* Checkout books
* Return books
* Track active transactions

###  Reservation System (Observer Pattern)

* Patrons get notified when a book becomes available

###  Recommendation System (Strategy Pattern)

* Recommends books based on patron history

---


##  How to Run

### Compile

```
javac -d . src/com/library/learntrack/Main.java
```

### Run

```
java com.library.learntrack.Main
```

---

##  Design Decisions

* **Map used for storage**

  * `ISBN → Book` (fast lookup O(1))
  * `ID → Patron`

* **Lending class used**

  * Tracks issue/return history cleanly



##  Design Patterns Used

### 1. Strategy Pattern

* Used for recommendation system
* Allows changing recommendation logic easily

### 2. Observer Pattern

* Used for reservation/notification system
* Patrons are notified when a book becomes available

---



## 📊 Class Diagram

```text
          +----------------+
          |     Book       |
          +----------------+
          | isbn           |
          | title          |
          | author         |
          | available      |
          +----------------+
                 ▲
                 |
          +----------------+
          |  Lending   |
          +----------------+
          | book           |
          | patron         |
          | issueDate      |
          | returnDate     |
          +----------------+
                 ▲
                 |
          +----------------+
          |    Patron      |
          +----------------+
          | id             |
          | name           |
          | history        |
          +----------------+

Services:
- BookService
- PatronService
- LendingService

Patterns:
RecommendationStrategy → HistoryBasedStrategy  
Observer → Patron notified when book available
```

---



## 👤 Author

Mannatjot Singh
