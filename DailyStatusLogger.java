import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class DailyStatusLogger {

    private static final String FOLDER_NAME = "dailyLogs";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Daily Status Logger =====");
            System.out.println("1) Single Entry");
            System.out.println("2) Multiple Entries");
            System.out.println("Type 'exit' to quit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("exit")) {
                System.out.println("👋 Exiting Daily Status Logger. Goodbye!");
                break;
            }

            switch (choice) {
                case "1":
                    addEntry(scanner);
                    break;
                case "2":
                    addMultipleEntries(scanner);
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please enter 1, 2, or 'exit'.");
            }
        }

        scanner.close();
    }

    private static void addEntry(Scanner scanner) {
        appendToFile(scanner);
    }

    private static void addMultipleEntries(Scanner scanner) {
        while (true) {
            System.out.print("\nEnter your name (or type 'exit' to stop): ");
            String name = scanner.nextLine().trim();
            if (name.equalsIgnoreCase("exit")) break;

            System.out.print("Enter your completed task: ");
            String task = scanner.nextLine().trim();

            appendToFile(name, task);
        }
    }

    private static void appendToFile(Scanner scanner) {
        System.out.print("\nEnter your name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter your completed task: ");
        String task = scanner.nextLine().trim();

        appendToFile(name, task);
    }

    private static void appendToFile(String name, String task) {
        try {
            // Ensure folder exists
            File folder = new File(FOLDER_NAME);
            if (!folder.exists()) folder.mkdir();

            // Get today’s date as file name
            String date = new SimpleDateFormat("ddMMyyyy").format(new Date());
            String fileName = FOLDER_NAME + File.separator + date + "_dailyStatus.txt";

            File file = new File(fileName);
            boolean isNewFile = file.createNewFile();

            // Write/append
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
                if (isNewFile) {
                    bw.write("Name\tTask");
                    bw.newLine();
                }

                bw.write(name + "\t" + task);
                bw.newLine();
            }

            System.out.println("✅ Entry saved successfully in " + fileName);

        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }
}
