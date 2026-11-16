package ClassCastException;

public class Main {
    public static void main(String[] args) {
        Object item = "Tea";
        try {
            Integer qty = (Integer) item;
            System.out.println(qty);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: item is not an Integer");
        }
        if (item instanceof Integer) {
            System.out.println("It is an Integer");
        } else {
            System.out.println("Checked first with instanceof: not an Integer");
        }
    }
}