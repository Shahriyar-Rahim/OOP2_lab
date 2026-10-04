package Static_variable_CLASSIC_exm;

class Person{
    static  int count = 0;

    Person() {
        count++;
        System.out.println(count);
    }
}

public class Main {
    static void main() {
        Person p1 = new Person();
        Person p2 = new Person();
        Person p3 = new Person();
    }
}
