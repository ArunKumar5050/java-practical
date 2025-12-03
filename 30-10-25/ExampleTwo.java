import java.io.FileOutputStream;

public class ExampleTwo {
    public static void main(String[] args) {
        //Creation of the File and adding some textual content to it
        try {
            FileOutputStream fos = new FileOutputStream("student.txt");
            //adding the text content and storing it in a variable
            //fos is a variable that is pointing towards the object of theclass FileOutputStream
            //fileoutputstream and input understands the data in the form of bytes only
            String data = "Hello Students, Welcome to Java";
            //Converting the text into the bytes
            byte[] mytext = data.getBytes();
            //Now writing the file
            fos.write(mytext);
            fos.close();
            System.out.println("File created and content written succesfully");
        } catch (Exception e) {
           System.out.println("An error occured");
           e.printStackTrace();
        }
    }
}
