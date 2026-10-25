package Multiple_interface_andAbstractMethod;

interface A{
    void show();
}

interface B{
    void display();
}

class C implements A,B{
    @Override
    public void show() {
        System.out.println("AKDB");
    }


    @Override
    public void display() {
        System.out.println("displaying");
    }
}

public class Main {
    static void main() {
        C ref = new C();
        ref.display();
        ref.show();
    }
}
