package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferReeader {
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new FileReader("src/FileHandling/Main.txt")
        );
        String l;
        while ((l=br.readLine()) != null) {
            System.out.println(l);
        }
        System.out.println("BufferedReader");
    }
}
