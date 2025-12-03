// it simply means declaring method with the same name in many classes such as parent class and child class. 
//
class movie {
    String movieName;

    movie(String movieName) {  
         //constructor name matches class name
        this.movieName = movieName;
    }

    void display() {
        System.out.println("Movie name: " + movieName);
    }
}

class Tollywood extends movie {
    String southmovie;
    Tollywood(String movieName, String southmovie) {
        super(movieName);
        this.southmovie = southmovie;
    }
}

class Bollywood extends movie {
    String hindimovie;

    Bollywood(String movieName, String hindimovie) {
        super(movieName);
        this.hindimovie = hindimovie;
    }

    void display() {
        super.display();
        System.out.println("The movie name is: " + movieName + " | Hindi movie name: " + hindimovie);
    }
}

public class methodOverriding {
    public static void main(String[] args) {
        Bollywood movie1 = new Bollywood("The Godfather", "Sultan");
        movie1.display();
    }
}
