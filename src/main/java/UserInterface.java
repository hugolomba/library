import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;
    private Library library;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {

        library = new Library();

        while (true) {

            greetings();
            printMenu();
            String userInput = scanner.nextLine();

            if (userInput.equals("6")) {
                library.saveToFile();
                break;
            }

            switch (userInput) {
                case "1": {
                    System.out.println("All Books: ");
                    library.printBooks();
                    break;
                }

                case "2": {
                    System.out.println("Available Books: ");
                    library.printAvailableBooks();
                    break;
                }

                case "3": {
                    System.out.println("Insert the title of the book you want to borrow:");
                    String searchedTitle = scanner.nextLine();

                    // find the book
                    Book foundBook = library.findBook(searchedTitle);
                    if (foundBook == null) {
                        System.out.println("Sorry, we do not have this book.");
                    }

                    if (foundBook.isAvailable()) {
                        System.out.println("We found the book: " + foundBook.getTitle() + ", " + foundBook.getAuthor() + "\n" + "Do you want to borrow this book? [Y/N]");
                        String userAnswer = scanner.nextLine();

                        if (userAnswer.toLowerCase().equals("y")) {
                            library.borrowBook(foundBook);
                        }
                    } else {
                        System.out.println("We found the book : " + foundBook.getTitle() + ", " + foundBook.getAuthor() + " but it is not available");
                    }


                    break;
                }

                case "4": {
                    System.out.println("Insert the title of the book you want to borrow:");
                    String searchedTitle = scanner.nextLine();

                    // find the book
                    Book foundBook = library.findBook(searchedTitle);
                    if (foundBook == null) {
                        System.out.println("Sorry, we do not have this book.");
                    }

                    if (!foundBook.isAvailable()) {
                        System.out.println("We found the book: " + foundBook.getTitle() + ", " + foundBook.getAuthor() + "\n" + "Do you want to return this book? [Y/N]");
                        String userAnswer = scanner.nextLine();

                        if (userAnswer.toLowerCase().equals("y")) {
                            library.returnBook(foundBook);
                        }
                    } else {
                        System.out.println("We found the book : " + foundBook.getTitle() + ", " + foundBook.getAuthor() + " but you did not borrow it.");
                    }
                    break;
                }


                case "5": {
                    System.out.println("Title");
                    String inputTitle = scanner.nextLine();
                    System.out.println("Author");
                    String inputAuthor = scanner.nextLine();
                    library.add(new Book(inputTitle, inputAuthor));
                    break;
                }
            }


        }





    }

    public void greetings() {
        System.out.println("Welcome!" + "\n" + "Your library has " + library.getSize() + (library.getSize() > 1 ? " registered books" : " registered book") + " and " + library.getAvailableBooks() + (library.getAvailableBooks() > 1 ? " of them are available" : " of them is available"));
    }

    public void printMenu() {
        System.out.println("Choose your option:" + "\n" + "1 - List All Books" + "\n" + "2 - List Available Books" + "\n" + "3 - Borrow A Book" + "\n" + "4 - Return A Book" + "\n" + "5 - Add Book" + "\n" + "6 - Exit");
    }


}
