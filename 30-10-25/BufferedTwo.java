import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedTwo {
    public static void main(String[] args) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("example.txt"));
            bw.write("Hello Students");
            bw.newLine();
            bw.write("Bufferred writer is very powerful");
             bw.newLine();
            bw.write("Bufferred writer2 is very powerful");
             bw.newLine();
            bw.write("Bufferred writer3 is very powerful");
            bw.close();
            System.out.println("Data Written succesfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

