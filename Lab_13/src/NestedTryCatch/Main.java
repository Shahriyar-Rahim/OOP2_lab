package NestedTryCatch;

public class Main {
    public static void main(String[] args) {
        String[] menu = {"Khichuri", "Tea", "Samosa"};
        int[] stock = {10, 5, 0};
        try {
            System.out.println("Taking order...");
            try {
                System.out.println("Servings: " + 100 / stock[2]);
            } catch (ArithmeticException e) {
                System.out.println("Inner: item out of stock");
            }
            System.out.println("Item: " + menu[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer: invalid item number");
        }
        System.out.println("Done");
    }
}