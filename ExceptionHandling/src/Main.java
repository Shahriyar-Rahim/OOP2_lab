import java.sql.SQLOutput;

public class Main {
    static void main(String[] args) {
        String[] menu = { "Khicuri", "Tea", "Samosa"};
        int[] stock = { 10, 0, 5};
        String specialItem = null;
        String userInput = "abc";


        for(int i = 1; i <=4; i++){
            try {
                switch (i) {
                    case 1:
                        int share = 300 / stock[1];
                        break;
                    case 2:
                        System.out.println(menu[5]);
                        break;
                    case 3:
                        System.out.println(specialItem.length());
                        break;
                    case 4:
                        int parsed = Integer.parseInt(userInput);
                        break;
                }
            } catch (ArithmeticException | NumberFormatException e) {
                System.out.println("[Math/Format Error]: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("[Index Error]: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("[Null Error]: Cannot call method on null object");
            } finally {
                System.out.println("-> Test Case " + i + " cleanup complete.\n");
            }
        }
    }
}