package FileHandling;

import java.io.FileReader;
import java.io.IOException;
// a = 96
public class Main {
    static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("src/FileHandling/Main.txt");

        int ch;

        while ((ch = fr.read()) != -1){
            System.out.print((char) ch);
        }
        System.out.println("\n");

        fr.close();
        System.out.println("Done");
    }
}
