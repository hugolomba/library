import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);
    private Library library;

    public void start() {
        System.out.println("Welcome! Please type the name of your library:");
        String libraryName = scanner.nextLine();
        library = new Library(libraryName);

    }

    public void menu() {
        System.out.println("Welcome to " + library.getName() + "!" + "\n" + "Your library has " + library.getSize() + " registered books." + "\n");
    }


}
