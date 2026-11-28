package Problem_2;

class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}

class InvalidQuantityException extends RuntimeException {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

class CanteenManager {
    public static void placeOrder(String item, int stock, int requestedQty) throws OutOfStockException {
        if(requestedQty <= 0) {
            throw new InvalidQuantityException("Invalid Qty Must be > 0. Got: " + requestedQty);
        }
        if(requestedQty > stock) {
            throw new OutOfStockException("Stock Error: '" + item + "' available: " + stock + ", requested: " + requestedQty);
        }
        System.out.println("Order Successfull: " + requestedQty + " x " + item);
    }
}

public class Main {
    static void main() {
        try {
            CanteenManager.placeOrder("Samosa", 5 , 2);
        } catch (OutOfStockException e) {
            System.out.println("Caught Cheked: " + e.getMessage());
        }

        try {
            CanteenManager.placeOrder("tea", 3, -1);
        } catch (InvalidQuantityException e) {
            System.out.println("Caught Unchecked Exception: " + e.getMessage());
        } catch (OutOfStockException e) {
            System.out.println("Caught checked exception: " + e.getMessage());
        }

        try {
            CanteenManager.placeOrder("Guava" , 1, 4);
        } catch (OutOfStockException e) {
            System.out.println("Caufht Checked Exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught General Exception: " + e.getMessage());
        }
    }
}
