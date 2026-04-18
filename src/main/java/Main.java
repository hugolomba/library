import java.io.FileWriter;
import java.util.Scanner;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserInterface ui = new UserInterface(scanner);

//        write in file

        try (FileWriter fileWriter = new FileWriter("library.txt", true)) {
            fileWriter.write("Writing test >>>>>>>>>>>>" + System.lineSeparator());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

//        read from file

        try (Scanner fileScanner = new Scanner(Paths.get("library.txt"))) {

            while (fileScanner.hasNextLine()) {
                String row = fileScanner.nextLine();
//                skip a empty row
                if (row.isEmpty()) {
                    continue;
                }

                System.out.println(row);
            }


        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }


        ui.start();

    }
}
