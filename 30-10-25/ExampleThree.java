//This example is all about reading the file data

import java.io.FileInputStream;
import java.io.IOException;

public class ExampleThree {
    public static void main(String[] args) {
         try(FileInputStream fis = new FileInputStream
         ("test.txt")) {
            //fis holds the test.txt file now
            // toh jo bhi text present hai "test.txt" file mei jo apko text ke form mei dikhta hai but for java it is in the form of bytes
            // uss ko store krne ke liye we created i variable of the type integer
           int i;
           while((i=fis.read())!=-1){
            System.out.println((char) i);
           } 
         } catch (IOException e) {
           e.printStackTrace();
         } 
    }
}
