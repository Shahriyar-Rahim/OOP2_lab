package Problem_1;

class A {
    String name;
    private int value;

    public A(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void Display() {
        System.out.println("Name: " + name + "Value: "+ value);
    }
}

class B extends A {
    double size;

    public B (String n, int v, double s){
        super(n,v);
        size = s;
    }

    @Override
    public void Display() {
        super.Display();
        System.out.println("Size: " + size);
        System.out.println("Value of A: " + getValue());
    }
}

 class C extends B {
    String e;

    public C (String n, int v, double s, String e){
        super(n,v,s);
        this.e = e;
    }

    public void showE(){
        System.out.println("Extra: " + e);
    }
}

public class Main {
    static void main() {
        C co = new C("Alpha", 44, 3.5, "SPecial Feature");
        co.Display();
        co.showE();

        A a = co;
        a.Display();

//        downcasting
        if(a instanceof C) {
            ((C) a).showE();
        }
    }
}
