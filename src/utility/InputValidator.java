package utility;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputValidator {

    private InputValidator() {
    }

    // -----------------------------
    // Validate Title
    // -----------------------------
    public static boolean isValidTitle(String title) {

        return title != null &&
                !title.trim().isEmpty() &&
                title.trim().length() <= 100;

    }

    // -----------------------------
    // Validate Description
    // -----------------------------
    public static boolean isValidDescription(String description) {

        return description != null &&
                description.trim().length() <= 500;

    }

    // -----------------------------
    // Validate Date Format
    // -----------------------------
    public static boolean isValidDate(String date) {

        try {

            LocalDate.parse(date);

            return true;

        }

        catch (DateTimeParseException e) {

            return false;

        }

    }

    // -----------------------------
    // Validate Future Date
    // -----------------------------
    public static boolean isFutureOrToday(String date) {

        try {

            LocalDate dueDate = LocalDate.parse(date);

            return !dueDate.isBefore(LocalDate.now());

        }

        catch (DateTimeParseException e) {

            return false;

        }

    }

    // -----------------------------
    // Integer Validation
    // -----------------------------
    public static boolean isInteger(String value) {

        if (value == null || value.trim().isEmpty()) {

            return false;

        }

        try {

            Integer.parseInt(value);

            return true;

        }

        catch (NumberFormatException e) {

            return false;

        }

    }

    // -----------------------------
    // Read Integer Safely
    // -----------------------------
    public static int readInt(Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            if (isInteger(input)) {

                return Integer.parseInt(input);

            }

            System.out.println("Invalid number. Try again.");

        }

    }

    // -----------------------------
    // Read Non Empty String
    // -----------------------------
    public static String readNonEmptyString(
            Scanner scanner,
            String message
    ) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            if (isValidTitle(input)) {

                return input.trim();

            }

            System.out.println("Input cannot be empty.");

        }

    }

    // -----------------------------
    // Read Due Date
    // -----------------------------
    public static LocalDate readDueDate(
            Scanner scanner
    ) {

        while (true) {

            System.out.print(
                    "Enter Due Date (yyyy-MM-dd): "
            );

            String date = scanner.nextLine();

            if (!isValidDate(date)) {

                System.out.println(
                        "Invalid date format."
                );

                continue;

            }

            if (!isFutureOrToday(date)) {

                System.out.println(
                        "Due date cannot be in the past."
                );

                continue;

            }

            return LocalDate.parse(date);

        }

    }

    // -----------------------------
    // Read Priority
    // -----------------------------
    public static int readPriorityChoice(
            Scanner scanner
    ) {

        while (true) {

            System.out.println();

            System.out.println("1. LOW");
            System.out.println("2. MEDIUM");
            System.out.println("3. HIGH");
            System.out.println("4. CRITICAL");

            System.out.print(
                    "Choose Priority: "
            );

            String input = scanner.nextLine();

            if (!isInteger(input)) {

                System.out.println(
                        "Invalid choice."
                );

                continue;

            }

            int choice =
                    Integer.parseInt(input);

            if (choice >= 1 && choice <= 4) {

                return choice;

            }

            System.out.println(
                    "Choose between 1 and 4."
            );

        }

    }

    // -----------------------------
    // Read Category
    // -----------------------------
    public static int readCategoryChoice(
            Scanner scanner
    ) {

        while (true) {

            System.out.println();

            System.out.println("1. PERSONAL");
            System.out.println("2. STUDY");
            System.out.println("3. WORK");
            System.out.println("4. HEALTH");
            System.out.println("5. SHOPPING");
            System.out.println("6. OTHER");

            System.out.print(
                    "Choose Category: "
            );

            String input = scanner.nextLine();

            if (!isInteger(input)) {

                System.out.println(
                        "Invalid choice."
                );

                continue;

            }

            int choice =
                    Integer.parseInt(input);

            if (choice >= 1 && choice <= 6) {

                return choice;

            }

            System.out.println(
                    "Choose between 1 and 6."
            );

        }

    }

}