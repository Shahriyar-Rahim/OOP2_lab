package TryWithResources;

import java.io.*;

// Custom class implementing AutoCloseable (like slides 69-77)
class CanteenResource implements AutoCloseable {
    private final String name;

    CanteenResource(String name) {
        this.name = name;
        System.out.println(name + " opened");
    }

    void use() {
        System.out.println("Using " + name);
    }

    @Override
    public void close() {
        System.out.println(name + " closed");
    }
}

public class Main {
    public static void main(String[] args) {
        // 1. Writing and reading menu.txt using try-with-resources (slides 82-85)
        try (FileWriter fw = new FileWriter("menu.txt")) {
            fw.write("Chicken Burger 180\n");
            fw.write("Beef Burger 220\n");
            fw.write("Pizza 250\n");
            fw.write("Sandwich 120\n");
            fw.write("Coffee 80\n");
            System.out.println("Menu saved successfully!");
        } catch (IOException e) {
            System.out.println("Error creating menu: " + e.getMessage());
        }

        System.out.println("\n===== CANTEEN MENU =====");
        try (BufferedReader br = new BufferedReader(new FileReader("menu.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading menu: " + e.getMessage());
        }

        // 2. Multiple custom AutoCloseable resources closing in reverse order (slides 76-78)
        System.out.println("\n===== RESOURCE CLOSING ORDER =====");
        try (CanteenResource a = new CanteenResource("Reader");
             CanteenResource b = new CanteenResource("Writer")) {
            a.use();
            b.use();
        }
    }
}