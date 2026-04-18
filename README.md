# 📚 Library Management System

A simple console-based library management system built in Java. The application allows users to manage books — listing, borrowing, returning, and adding new ones — with data persistence via a CSV file.

## Features

- List all registered books
- List only available books
- Borrow a book
- Return a book
- Add a new book
-  Save library state to a CSV file (persisted between sessions)

## Project Structure

```
├── Main.java            # Entry point
├── UserInterface.java   # Console menu and user interaction
├── Library.java         # Core library logic (add, borrow, return, search)
├── Book.java            # Book model
├── BookTest.java        # Unit tests for Book
├── LibraryTest.java     # Unit tests for Library
└── library.csv          # Persistent storage (auto-generated)
```

## How to Run

**1. Compile all Java files:**
```bash
javac *.java
```

**2. Run the application:**
```bash
java Main
```

> A `library.csv` file will be created automatically in the same directory to save your data.

## Usage

When the application starts, a menu will be displayed:

```
Welcome!
Your library has X registered books and Y of them are available

Choose your option:
1 - List All Books
2 - List Available Books
3 - Borrow A Book
4 - Return A Book
5 - Add Book
6 - Exit
```

Choose an option by typing the corresponding number and pressing Enter. On exit (option `6`), all changes are saved to `library.csv`.

## Data Persistence

Books are stored in a `library.csv` file in the following format:

```
Title,Author,Available
The Great Gatsby,F. Scott Fitzgerald,true
1984,George Orwell,false
```

## Tests

The project includes unit tests written with **JUnit 5**.

**BookTest.java** covers:
- Book creation (title and author)
- Book should be available when created
- Book should not be available after being borrowed

**LibraryTest.java** covers:
- Library storage should start empty
- Library size should increase after adding a book
- Book should not be available after being borrowed
- Book should be available after being returned
- Available book count should be correct

**To run the tests**, add JUnit 5 to your project and run via your IDE (IntelliJ, Eclipse) or with Maven/Gradle.

## Requirements

- Java 8 or higher
- JUnit 5 (for running tests)
