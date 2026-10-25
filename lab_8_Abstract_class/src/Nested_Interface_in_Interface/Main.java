package Nested_Interface_in_Interface;

class Computer {
    interface USBDevice{
        void connect();
    }
}

class Mouse implements Computer.USBDevice {
    public void connect() {
        System.out.println("dlfnv");
    }
}

public class Main {
    static void main() {
        Mouse m = new Mouse();
        m.connect();
        Computer.USBDevice m1 = new Mouse();
        m1.connect();
    }
}
