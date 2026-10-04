package SImple_abstract_class;

abstract class Person{
    String name;
    int age;
    abstract void displayRole();
}

abstract class Student extends Person{

}

class FinalYearStudent extends Student {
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
        FinalYearStudent s = new FinalYearStudent();
        s.name = "SHahriyar";
        s.age = 21;
        s.id = 59;
        s.displayRole();
    }
}
