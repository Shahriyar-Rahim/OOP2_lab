package default_in_Interfce;

interface displayy{
    void display(); // interface is by default public and abstract, after java 9 we can use a concrete method by using default keyword
    default void rntry(){
        System.out.println("aksbg");
    }
}

class Person implements displayy{
    @Override
    public void display() {
        System.out.println("aksfbv");
    }

    @Override
    public void rntry() {
        System.out.println("afbv edited");
    }
}

public class Main {
    static void main() {
        Person p = new Person();
        p.display();
        p.rntry();
    }
}
