package userDefined;

class BokaError extends RuntimeException {
    public BokaError(String message) {
        super(message);
    }
}

public class Main {
    static void xyz(int g) {
        if(g <= 0) {
            throw new BokaError("sklhdfgb");
        }
        System.out.println("k;dfb");
    }

    static void main() {
        try {
            xyz(-8);
        } catch (BokaError e) {
            System.out.println("d;kjb error g");
        }
    }
}
