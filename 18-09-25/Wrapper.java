public class Wrapper{
    public static void main(String[] args) {
        Integer wrappedInt = 100;
        int primitiveInt = wrappedInt; // Auto-boxing
        System.out.println("wrapped :"+ wrappedInt);
        System.out.println("primitive :"+ primitiveInt);
        

        Integer parsed = Integer.parseInt("123");
        System.out.println("parsed :"+ parsed);

        System.out.println("next integer value exist :" + Integer.MAX_VALUE);
    }

}