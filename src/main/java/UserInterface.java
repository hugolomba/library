import java.util.Scanner;

public class UserInterface {

    private Scanner scanner;
    private Library library;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("Welcome! Please type the name of your library:");
        library = new Library();

        while (true) {
            greetings();
            printMenu();
            String userInput = scanner.nextLine();

            if (userInput.equals("6")) {
                break;
            }

            switch (userInput) {
                case "1":
                    System.out.println("All Books: ");
                    library.printBooks();
                    break;

                case "2":
                    System.out.println("Available Books: ");
                    library.printAvailableBooks();
                    break;

                case "3":
                    System.out.println("Insert the title of the book you want to borrow:");
                    String searchedTitle = scanner.nextLine();

                    library.borrowBook(searchedTitle);
                    break;

                case "4":



                case "5":
                    System.out.println("Title");
                    String inputTitle = scanner.nextLine();
                    System.out.println("Author");
                    String inputAuthor = scanner.nextLine();
                    library.add(new Book(inputTitle, inputAuthor));
                    break;
            }


        }





    }

    public void greetings() {
        System.out.println("Welcome to " + library.getName() + "!" + "\n" + "Your library has " + library.getSize() + (library.getSize() > 1 ? " registered books." : " registered book.") + " and " + library.getAvailableBooks() + (library.getAvailableBooks() > 1 ? " books available" : " book available"));
    }

    public void printMenu() {
        System.out.println("Choose your option:" + "\n" + "1 - List All Books" + "\n" + "2 - List Available Books" + "\n" + "3 - Borrow A Book" + "\n" + "4 - Return A Book" + "\n" + "5 - Add Book" + "\n" + "6 - Exit");
    }


}
