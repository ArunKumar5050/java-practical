public class Arrays {
    public static void main(String[] args) {
        // an arraay is the fixed size collection of similar data types
        //this LHS part is being created inside stack memoryand the RHS part is being created inside heap memory
        // if we initialize an array like this then we have to provide the size of the array
        // if we initialize an string array like this then we have to provide the size of the array

        int arr[] = {1, 2, 3, 4, 5};
        int arr2[] = new int[5];
        System.out.println("Array elements are:"+arr2[0] + " " + arr2[1] + " " + arr2[2] + " " + arr2[3] + " " + arr2[4]);
        
    }
}