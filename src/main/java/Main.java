import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserInterface ui = new UserInterface(scanner);

//        try {
//            List<String> lines = Files.readAllLines(Paths.get("library.txt"));
//
//            for (String line : lines) {
//                // Example: "Title,Author,Year"
////                String[] parts = line.split(",");
////
////                String title = parts[0];
////                String author = parts[1];
////                int year = Integer.parseInt(parts[2]);
//
//                System.out.println(line);
//
//
//            }
//
//        } catch (IOException e) {
//            System.out.println("Error reading file: " + e.getMessage());
//        }

//        write in file
//
//        try (FileWriter fileWriter = new FileWriter("library.txt", true)) {
//            fileWriter.write("Writing test >>>>>>>>>>>>" + System.lineSeparator());
//
//        } catch (Exception e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//
//     read from file
//
//        try (Scanner fileScanner = new Scanner(Paths.get("library.txt"))) {
//
//            while (fileScanner.hasNextLine()) {
//                String row = fileScanner.nextLine();
//                skip a empty row
//                if (row.isEmpty()) {
//                    continue;
//                }
//
//                System.out.println(row);
//            }
//
//
//        } catch (Exception e) {
//            System.out.println("Error: " + e.getMessage());
//        }


        ui.start();

    }
}
