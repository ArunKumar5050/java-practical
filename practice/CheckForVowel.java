import java.util.Scanner;


public NoVowelException(String message) {
    super(message);
        
}

public class CheckForVowel {
    static void CheckForVowel(String str) throws NoVowelException{
        if(!str.toLowerCase().matches(".*[aeiou].*")){
            throw new NoVowelException("the string doesn't contain any vowel");

        }
    }
    public static void main(String args[]){

    }
}
