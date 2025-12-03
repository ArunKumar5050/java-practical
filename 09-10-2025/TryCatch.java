public class TryCatch {
    public static void main(String[] args) {
        try{
            int data = 1010;

        }catch(ArithmeticException e){
            System.out.println("divide by 0 is not possible" + e.getMessage());
            
        }
       }
}