class Outer{
    private int outerValue = 10;

    class Inner{
        void display(){
            
            System.out.println("Outer Int: " + outerValue);
            
        }
        
}
}
public class innerOne{
    public static void main(String[] args) {
        Outer o1 = new Outer();
        Outer.Inner i1 = o1.new Inner();
        i1.display();
    }
}