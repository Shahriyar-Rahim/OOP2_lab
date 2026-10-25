package Two_Abstravct_method_inParen_Class;

abstract class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    static void info(){
        System.out.println("Info from Person which is static");
    }

    abstract void display();
    abstract void result();
}

abstract class Student extends Person {
    int id;
    Student(String name, int age, int id ){
        super(name, age);
        this.id = id;
    }

    @Override
    void display() {
        System.out.println("Name: "+ name);
        System.out.println("Age: " + age);
        System.out.println("ID: " + id);
    }
}

class FInalYear extends Student{
    double cg;

    FInalYear(String name, int age, int id, double cg){
        super(name, age, id);
        this.cg = cg;
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: "+ cg);
    }

    @Override
    void result() {
        System.out.println("The result is a record");
    }
}

public class Main {
    static void main() {
        Person.info();
//        Person s = new Student("Shahriyar", 21, 59);
//        s.display();

        Person p1 = new FInalYear("AKdbf", 21, 45, 3.8);
        p1.display();

//        p1.cg; cannot be accessed because no common thing id between them
        FInalYear f = (FInalYear) p1;
//        p1.cg;
    }
}
