package example.exception;

public class InvalidNumberOfDaysException extends RuntimeException {
    public InvalidNumberOfDaysException(String message) {
        super(message);
    }
}
