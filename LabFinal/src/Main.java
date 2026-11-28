import javax.sound.sampled.ReverbType;
import java.util.BitSet;

interface Reservable{
    int CAPACITY = 40;

    void reserveSeat(int seats);

    default void notice() {
        System.out.println("Carry your ID card while boarding");
    }
}

interface BIllable{
    void printFare();

    static void header() {
        System.out.println("BAUST Transport OFFIce");
    }
}

class CampusBus implements Reservable, BIllable {
    String name;
    int bookSeats = 0;

    public CampusBus(String n, int bs) {
        this.name = n;
        this.bookSeats = bs;
    }

    public void shoeName() {
        System.out.println("Bus Name: " + name);
    }

    @Override
    public void reserveSeat(int seats) {
        if(bookSeats + seats > CAPACITY) {
            System.out.println("Not enough seats available");
        } else {
            bookSeats += seats;
            System.out.println(seats + " seats reserved");
        }
    }

    @Override
    public void printFare() {
        System.out.println("tota fare: " + (bookSeats * 25) + " TK");
    }
}

public class Main {
    static void main() {
        CampusBus b = new CampusBus("padma", 30);
        BIllable.header();
        b.notice();
        b.shoeName();
        b.reserveSeat(12);
        b.printFare();

        Reservable rref = b;
        rref.reserveSeat(3);

        BIllable billref = b;
        billref.printFare();

        //billref.showName();  // NOT POSSIBLE: Compile-time error because showName() is not declared in the Billable interface.
    }
}