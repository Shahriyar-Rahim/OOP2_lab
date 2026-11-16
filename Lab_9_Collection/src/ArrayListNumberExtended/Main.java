package ArrayListNumberExtended;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter integers one by one (type 'done' when finished):");

        // Dynamic input loop
        while (sc.hasNextInt()) {
            num.add(sc.nextInt());
        }

        // Print the initial user input
        System.out.println("\nInitial list: " + num);

        // Perform updates only if the list has enough elements to prevent errors
        if (num.size() > 2) {
            num.set(2, 100); // Changes the 3rd element (index 2) to 100
        } else {
            System.out.println("List is too short to set index 2.");
        }

        // Remove the number 40 if it exists
        num.remove(Integer.valueOf(40));

        // Check for 100 and print final array
        System.out.println("Contains 100? " + num.contains(100));
        System.out.println("Final list: " + num);

        sc.close();
    }
}
