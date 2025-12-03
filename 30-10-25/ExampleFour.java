import java.io.FileOutputStream;
import java.io.IOException;

public class ExampleFour {
    public static void main(String[] args) {
        try(FileOutputStream fos = new FileOutputStream("student.txt")) {
            String text = "Hello JECEC Students";
            fos.write(text.getBytes());
            System.out.println("File has been modified successfully");
        } catch (IOException e) {
          System.out.println("An error occured");
          e.printStackTrace();
        }
    }
}
