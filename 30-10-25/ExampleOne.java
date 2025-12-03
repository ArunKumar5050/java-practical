import java.io.File;
import java.io.IOException;

public class ExampleOne{
    public static void main (String [] args){
        //Creating an empty .txt file in java
        try{
            //calling the file class 
            // i have given the command to create the file
          File myfile = new File("example.txt");
          //below method will actually create a new file in your folder
          if(myfile.createNewFile()){
            System.out.println("File has been created Successfully");
          }else{
              System.out.println("File already exists");
          }
        }catch(IOException e){
         System.out.println("An error occured");
         e.printStackTrace();
        }
    }
}