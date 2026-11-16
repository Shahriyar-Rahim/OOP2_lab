package Provblem_4;

interface Gate {
    void welcomeMorning();
    void welcomeEvening();

    default void campusRUle() {
        System.out.println("keep yur ID card safe");
    }
}

interface ExitGate extends Gate{
    void sayGoodBye();
}

class MainG implements ExitGate{
    @Override
    public void welcomeEvening() {
        System.out.println("Good Morning");
    }

    @Override
    public void welcomeMorning() {
        System.out.println("afdjnb");
    }

    @Override
    public void sayGoodBye() {
        System.out.println("djgf");
    }
}

public class Main {
    static void main() {
        MainG m = new MainG();
        m.sayGoodBye();
        m.welcomeEvening();
        m.welcomeMorning();
        m.campusRUle();

        Gate g = m;
        g.welcomeEvening();

        if(g instanceof ExitGate) {
            ((ExitGate) g).sayGoodBye();
        }
    }
}
