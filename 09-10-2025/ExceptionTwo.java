public class ExceptionTwo {
    public static void main(String[] args) {
        
        try {
            try {
                int data = 10/10;
                
            }catch(ArithmeticException e){
                System.out.println("divide by 0 is not possible" + e.getMessage());
                
            }
            int arr[]= new int [3];
            arr[5] = 40;
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bounds: " + e.getMessage());

        } 
    }

}