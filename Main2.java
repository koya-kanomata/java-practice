import java.util.Scanner;

public class Main2 {
    private static final int MENU_REGISTER_SUBJECT = 1;
    private static final int MENU_ADD_RECORD = 2;
    private static final int MENU_SHOW_SUMMARY = 3;
    private static final int MENU_EXIT = 0;

    public static void main(String[] args) {
        runMenuLoop();
    }

    private static void runMenuLoop() {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                int choice = readInt(scanner, "Select menu: ");

                switch (choice) {
                    case MENU_REGISTER_SUBJECT:
                        handleRegisterSubject();
                        break;
                    case MENU_ADD_RECORD:
                        handleAddRecord();
                        break;
                    case MENU_SHOW_SUMMARY:
                        handleShowSummary();
                        break;
                    case MENU_EXIT:
                        System.out.println("Exit application.");
                        running = false;
                        break;
                    default:
                        System.out.println("Please enter 0, 1, 2, or 3.");
                        break;
                }

                System.out.println();
            }
        }
    }

    private static void printMenu() {
        System.out.println("==== StudyConsole ====");
        System.out.println("1. Register subject");
        System.out.println("2. Add study record");
        System.out.println("3. Show summary");
        System.out.println("0. Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Enter a number.");
            scanner.nextLine();
        }
    }

    private static void handleRegisterSubject() {
        System.out.println("[TODO] Register subject");
    }

    private static void handleAddRecord() {
        System.out.println("[TODO] Add study record");
    }

    private static void handleShowSummary() {
        System.out.println("[TODO] Show summary");
    }
}
