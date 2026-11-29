package pr19;

public class InvalidINN extends Exception {
    public InvalidINN(String errorMessage) {
        super(errorMessage);
    }
}