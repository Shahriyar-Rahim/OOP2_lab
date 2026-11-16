package ArrayList;

import java.util.ArrayList;

public class Main {
    static void main() {
        ArrayList<Integer> name = new ArrayList<>(); //<String> this is generic, we tell it which type of data we want to store
//        name.add("sdgb");
        name.add(5);
//        String nname = (String) name.get(1);
//        System.out.println(nname);
        ArrayList<String> address = new ArrayList<>();
        address.add("Shyampur");
        address.add("awg");
        address.add("w4gwg");
        System.out.println(address);
        System.out.println(address.size());
        System.out.println(address.isEmpty());

        address.set(1, "hello");
        System.out.println(address);
        System.out.println(address.indexOf("w4gwg"));
        Boolean f = address.contains("nai");
        System.out.println(f);

        ArrayList<String> addr = new ArrayList<>();
        addr.add("dln");
        addr.add("earg");

        addr.addAll(address);

        System.out.println(addr);
    }
}
