import java.util.Scanner;

/**
 * Entry point of the Advanced File Organizer application.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("   Welcome to Advanced File Organizer    ");
        System.out.println("=========================================");

        // Ask the user for the directory path dynamically
        System.out.print("Please enter the absolute path of the folder to sort: ");
        String targetPath = scanner.nextLine().trim();

        // Instantiate our sorter and run the logic
        FileSorter fileSorter = new FileSorter();
        fileSorter.sortDirectory(targetPath);

        scanner.close();
    }
}