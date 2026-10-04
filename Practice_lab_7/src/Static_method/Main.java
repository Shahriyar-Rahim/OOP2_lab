package Static_method;

class Person{
    static void show() {
        System.out.println("Person");
    }
}

class Student extends Person{
    static void show() {
        System.out.println("Student");
    }
}

public class Main {
    static void main() {
        Person.show();
        Student.show();
    }
}
