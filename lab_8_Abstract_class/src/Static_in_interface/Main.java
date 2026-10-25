package Static_in_interface;

interface displayable{
    void  display();
    default void entry(){
        System.out.println("aekrg ");
    }

    static void rrtry(){
        System.out.println("afb");
    }

    default void entryMorning(){
        String s = "kdbg";
        Hi(s);
    }

    default void entryEve(){
        String s1 = "aorng";
        Hi(s1);
    }

    private void Hi(String time) {
        System.out.println(time + "Welocome to BAUsT");
    }
}

public class Main {
    static void main() {
        displayable.rrtry();
    }
}
