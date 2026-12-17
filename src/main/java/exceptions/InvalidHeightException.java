package exceptions;

public class InvalidHeightException extends IllegalArgumentException {
    public InvalidHeightException(String message) {
        super(message);
    }
}
