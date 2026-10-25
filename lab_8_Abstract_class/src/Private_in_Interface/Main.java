package Private_in_Interface;

interface Displayable {
    void display();

    default void entryMorning() {
        String s ="Good Morning";
        Hi(s);
    }

    default void entryEvening() {
        String s1 = "Good evening";
        Hi(s1);
    }

    private void Hi(String time) {
        System.out.println(time + "Welcoe to baust");
    }
}

class Person implements Displayable{
    public void display(){
        entryEvening();
        entryMorning();
//        Hi(); it is not possible
    }
}

public class Main {
    static void main() {
        Person p = new Person();
        p.display();
        p.entryMorning();
        p.entryEvening();

//        p.Hi("akfsb");
    }
}
