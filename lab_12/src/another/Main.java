package another;

public class Main {
    static void main() {
        String[] inp = {"5", "abc", "0"};

        for(String s: inp) {
            try {
                int q = Integer.parseInt(s);
                System.out.println("Each gets: " + 100 / q);
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("Invalid q: "+ s+ " ': " + e.getMessage());
            }
            System.out.println("dome");
        }
    }
}
