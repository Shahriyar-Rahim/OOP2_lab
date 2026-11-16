package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriting {
    static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("src/FileHandling/Main.txt", true);
        fw.write("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa\n");
        fw.write("A;KRHDGERB\nAAAAAAAAAAAAAAAAAAAAAAAAA\nKWBGFUIBJASFBC\n");
        fw.close();
        System.out.println("File Writing done");

        BufferedReader br = new BufferedReader(
                new FileReader("src/FileHandling/Main.txt")
        );

        String l;

        while ((l = br.readLine()) != null){
            System.out.println(l);
        }
        br.close();
        System.out.println("Khayni OOOOO");
    }
}
