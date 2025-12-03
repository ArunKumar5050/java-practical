// this keyword is used to bind the instance variable to the current object. 
// in the above example, 'name' is an instance variable and 'name' is a parameter in the constructor. When an object is created using the constructor, the instance variables are initialized with the values provided in the constructor parameters.



class MarvelHeros{
    String name;
    int year;

    MarvelHeros(String name, int year){
        this.name = name;
        this.year = year;
    }   
    void display(){
        System.out.println("Hero name: " + name + " Year of debut: " + year);
    }
}


public class thiskeyword {
    public static void main(String[] args) {
        MarvelHeros hero1 = new MarvelHeros("Iron", 1963);
        MarvelHeros hero2 = new MarvelHeros("Captain America", 1941);
        MarvelHeros hero3 = new MarvelHeros("Thor", 1962);
        hero1.display();
        hero2.display();
        hero3.display();
        

    }
}