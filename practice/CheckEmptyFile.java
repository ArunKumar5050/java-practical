import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class EmptyFileException extends Exception {
    public EmptyFileException(String message) {
        super(message);
    }
}

public class CheckEmptyFile {
    public static void main(String[] args) {
        try {
            File file = new File("data.txt"); // file to read
            if (!file.exists()) {
                throw new FileNotFoundException("File not found!");
            }
            Scanner sc = new Scanner(file);
            if (!sc.hasNextLine()) {
                sc.close();
                throw new EmptyFileException("The file is empty!");
            }
            System.out.println("File contents:");
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (EmptyFileException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}