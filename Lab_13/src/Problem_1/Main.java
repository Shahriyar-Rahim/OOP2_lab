package Problem_1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Custom Exception for invalid ID length
class InvalidIdException extends Exception {
    public InvalidIdException(String message) {
        super(message);
    }
}

// Custom Exception for out-of-range age
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Main {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice;

        System.out.println("=== Student Record System ===");

        do {
            try {
                System.out.print("\nEnter Student ID (5 characters): ");
                String id = scanner.nextLine().trim();
                validateId(id);

                System.out.print("Enter Student Name: ");
                String name = scanner.nextLine().trim();

                System.out.print("Enter Student Age (17-30): ");
                String ageInput = scanner.nextLine().trim();

                // Throws built-in NumberFormatException if ageInput is not a valid integer
                int age = Integer.parseInt(ageInput);
                validateAge(age);

                // Only reached if all validations pass
                saveStudentToFile(id, name, age);
                System.out.println("Success: Student record saved.");

            } catch (InvalidIdException | InvalidAgeException e) {
                System.out.println("Validation Error: " + e.getMessage());
                System.out.println("Student record rejected.");
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Age must be a valid whole number.");
                System.out.println("Student record rejected.");
            } catch (IOException e) {
                System.out.println("File Error: Could not write to file - " + e.getMessage());
            }

            System.out.print("\nDo you want to add another student? (yes/no): ");
            choice = scanner.nextLine().trim();

        } while (choice.equalsIgnoreCase("yes"));

        scanner.close();

        // Display all saved records from the file
        displayRecordsFromFile();
    }

    // Validates that ID is strictly 5 characters
    private static void validateId(String id) throws InvalidIdException {
        if (id == null || id.length() != 5) {
            throw new InvalidIdException("ID must be exactly 5 characters long (you entered " + id.length() + ").");
        }
    }

    // Validates that age is between 17 and 30 inclusive
    private static void validateAge(int age) throws InvalidAgeException {
        if (age < 17 || age > 30) {
            throw new InvalidAgeException("Age must be between 17 and 30 (you entered " + age + ").");
        }
    }

    // Appends valid student data to the text file
    private static void saveStudentToFile(String id, String name, int age) throws IOException {
        // 'true' enables append mode in FileWriter
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write("ID: " + id + " | Name: " + name + " | Age: " + age + System.lineSeparator());
        }
    }

    // Reads and prints the contents of the file
    private static void displayRecordsFromFile() {
        System.out.println("\n=== Saved Student Records ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean isEmpty = true;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                isEmpty = false;
            }
            if (isEmpty) {
                System.out.println("No valid student records found.");
            }
        } catch (IOException e) {
            System.out.println("No records to display yet (file could not be read or does not exist).");
        }
    }
}