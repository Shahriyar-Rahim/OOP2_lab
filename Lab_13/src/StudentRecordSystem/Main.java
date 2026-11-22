package StudentRecordSystem;

import java.io.*;
import java.util.*;

class InvalidIdException extends Exception {
    public InvalidIdException(String m) {
        super(m);
    }
}

class DuplicateException extends Exception {
    public DuplicateException(String m){
        super(m);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String m){
        super(m);
    }
}

class Student {
    private final String id;
    private final String name;
    private final int age;

    public Student(String id, String name, String ageText)
            throws InvalidIdException, InvalidAgeException, NumberFormatException {
        if (id == null || id.length() < 10 && id.length() > 16) {
            throw new InvalidIdException("ID must be exactly 5 characters long (got " + (id == null ? 0 : id.length()) + ").");
        }
        if (id.contains(",") || name.contains(",")) {
            throw new IllegalArgumentException("ID and Name cannot contain commas in CSV format.");
        }

        int parsedAge = Integer.parseInt(ageText);

        if (parsedAge < 17 || parsedAge > 30) {
            throw new InvalidAgeException("Age must be between 17 and 30 (got " + parsedAge + ").");
        }

        this.id = id;
        this.name = name;
        this.age = parsedAge;
    }

    public String getId() {
        return id;
    }


    public String toCSV() {
        return id + "," + name + "," + age;
    }

    public static  Student fromCSV(String csvLine)
        throws InvalidIdException, InvalidAgeException, NumberFormatException {
            String[] parts = csvLine.split(",");

            if(parts.length != 3) {
                throw new IllegalArgumentException("Malformed CSV Line: " + csvLine);
            }
            return   new Student(parts[0].trim(), parts[1].trim(), parts[2].trim());
        }

        @Override
        public String toString() {
        return String.format("ID: %-6s | Name: %-20s | Age: %d", id, name, age);
        }
}

public class Main{
    private static final String FILE_NAME = "students.csv";

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice;

        System.out.println("Student Record System");
        do {
            try {
                System.out.print("\nEnter Student ID (10-16 characters): ");
                String id = scanner.nextLine().trim();

                System.out.print("Enter student name: ");
                String name = scanner.nextLine().trim();

                System.out.print("Enter student age (17-30): ");
                String ageInput = scanner.nextLine().trim();

                Student s = new Student(id, name, ageInput);
                ensureUniqueId(s.getId());
                saveStudent(s);
                System.out.println("Success: student record saved");
            } catch (InvalidIdException | DuplicateException | InvalidAgeException e) {
                System.out.println("Validation Error: " + e.getMessage());
                System.out.println("Student Record Rejected");
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Age must be a valid whole number.");
                System.out.println("Student record rejected.");
            } catch (IllegalArgumentException e) {
                System.out.println("Input Error: " + e.getMessage());
                System.out.println("Student record rejected.");
            } catch (IOException e) {
                System.out.println("File Error: Could not access CSV file - " + e.getMessage());
            }

            System.out.print("\nDo you want to add another student? (yes/no): ");
            choice = scanner.nextLine().trim();
        } while (choice.equalsIgnoreCase("yes"));
        scanner.close();
        displayRecordsFromCsv();
    }

    private static void ensureUniqueId(String candidateId) throws DuplicateException, IOException {
        File file = new File(FILE_NAME);
        if(!file.exists()){
            return;
        }

        Set<String> existingIds = new HashSet<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = reader.readLine()) != null){
                if(line.isBlank()) continue;
                String[] parts = line.split(",");
                if(parts.length >= 1) {
                    existingIds.add(parts[0].trim().toLowerCase());
                }
            }
        }

        if(existingIds.contains(candidateId.toLowerCase())){
            throw new DuplicateException("Student ID '" + candidateId + "' already exists in " + FILE_NAME + ".");
        }
     }

     private static void saveStudent(Student student) throws IOException {
        try(FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(student.toCSV() + System.lineSeparator());
        }
     }

     private static void displayRecordsFromCsv() {
         System.out.println("Saved student record");

         try(BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
             String line;
             boolean isEmpty = true;

             while ((line = reader.readLine()) != null) {
                 if(line.isBlank()) continue;
                 try {
                     Student student = Student.fromCSV(line);
                     System.out.println(student);
                     isEmpty = false;
                 } catch (Exception e) {
                     System.out.println("Skipped corrupted CSV record: " + line);
                 }
             }
             if(isEmpty) {
                 System.out.println("NO valid student records found");
             }
         } catch (IOException e) {
             System.out.println("No records to display yet..");
         }
     }
}
