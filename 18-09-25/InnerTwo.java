class Outer{
    private static int outerStaticValue = 10;
    static class StaticInner{
        void display(){
            System.out.println("Outer Static Int: " + outerStaticValue);
        }
    }
}

public class InnerTwo{
    public static void main(String[] args) {
        Outer.StaticInner s1 = new Outer.StaticInner();
        // since the dislay is the non-static inside an static class we need to create an object to display 
        s1.display();
    
    }
}