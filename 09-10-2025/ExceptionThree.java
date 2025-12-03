class CustomError extends Exception {
    CustomError(String message) {
        super(message);
    }
}

public class ExceptionThree {
    static void validate(int marks) throws CustomError {
        if (marks < 0 || marks > 100)
            throw new CustomError("Marks should be between 0 and 100");
        System.out.println("Marks are valid");
    }

    public static void main(String[] args) {
        try {
            validate(100);
            validate(150);
        } catch (CustomError e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}
