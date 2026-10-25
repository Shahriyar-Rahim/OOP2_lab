package Static;

interface Displayable {
    int num1 = 10;

    void display();

    default void entryMorning() {
        String s = "Good Morning";
        greeting(s);
    }

    default void entryEvening() {
        String s = "Good Evening";
        greeting(s);
    }

    private void greeting(String time) {
        System.out.println(time + " Welcome to BAUST.");
    }

    static void info() {
        System.out.println("Static method in Interface");
    }
}

interface EntryStatus {
    void entry();
}

class Computer {
    interface USBDevice {
        void connect();
    }
}

class Person implements Displayable, EntryStatus {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println(name + " " + age);
    }

    public void entry() {
        System.out.println("Entry Granted");
    }
}

class Mouse implements Computer.USBDevice {
    public void connect() {
        System.out.println("Mouse connected");
    }
}

public class Main {
    public static void main(String[] args) {
        Person p = new Person("Karim", 25);
        p.display();
        p.entry();
        p.entryMorning();
        p.entryEvening();

        Displayable.info();
        System.out.println("Constant Value: " + Displayable.num1);

        Computer.USBDevice m = new Mouse();
        m.connect();
    }
}