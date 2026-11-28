package Problem_3;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidIdException extends Exception {
    public InvalidIdException(String message) {
        super(message);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}


public class Main {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String fileName = "students.txt";

        try {
            System.out.print("Enter 5-character Student ID: ");
            String id = s.nextLine().trim();
            if(id.length() != 5) {
                throw new InvalidIdException("ID Length != 5 Got: " + id.length());
            }

            System.out.print("Enter name: ");
            String name = s.nextLine().trim();

            System.out.print("Enter age(17-30): ");
            int age = s.nextInt();
            if(age < 17 || age > 30) {
                throw new InvalidAgeException("Age out of range" + age);
            }

            try(FileWriter fw = new FileWriter(fileName, true)) {
                fw.write(id + ", " + name + ", " + age + "\n");
                System.out.println("Record saved successfully");
            } catch (Exception e) {
                System.out.println("File write Error" + e.getMessage());
            }
        } catch (InputMismatchException e) {
            System.out.println("Input Error: Age must be a valid integer number");
            s.nextLine();
        } catch (InvalidIdException e) {
            System.out.println("Validation Error (ID): " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Validation Error (Age): " + e.getMessage());
        }

        try(BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File Not found!!!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        s.close();
    }
}
