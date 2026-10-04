package Static_variable;

class Student {
    String name;
    int id;
    static  String university = "BAUST";

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("University: "+ university);
    }
}

public class Main {
    public void main() {
        Student s1 = new Student();
        s1.name = "Mahir";
        s1.id = 101;
//        s1.university = "sdfh";
        s1.displayInfo();

        Student s2 = new Student();
        s2.name = "aslf";
        s2.id = 1022;
        System.out.println(Student.university);
        s2.displayInfo();
    }
}
