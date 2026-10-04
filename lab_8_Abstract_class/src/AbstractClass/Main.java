package AbstractClass;

abstract class Person{
    String name;
    int age;
    abstract void displayRole();
}

class Student extends Person{
    int id;

    @Override
    void displayRole() {
        System.out.println("Name: "+ name);
        System.out.println("Role: Student");
        System.out.println("Age: "+ age);
        System.out.println("ID: " + id);
    }
}

public class Main {
    static void main() {
        Student s = new Student();
        s.name = "SHahriyar";
        s.age = 21;
        s.id = 59;
        s.displayRole();
    }
}
