package Propagation;

public class Main {
    static void checkStock(int stock) {
        System.out.println("checkStock starts");
        int servings = 100 / stock;
        System.out.println("Servings: " + servings);
    }
    static void takeOrder(int stock) {
        System.out.println("takeOrder starts");
        try {
            checkStock(stock);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("takeOrder ends");
    }
    public static void main(String[] args) {
        System.out.println("main starts");
        takeOrder(0);
        System.out.println("main ends");
    }
}