package Interface;

interface Person{
    void display();
}

class Student implements Person{
    public void display() {
        System.out.println("Hello");
    }
}

public class Main {
    static void main() {
        Student s = new Student();
        s.display();
    }
}
