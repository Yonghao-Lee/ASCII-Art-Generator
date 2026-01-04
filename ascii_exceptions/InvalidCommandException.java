package ascii_exceptions;

/**
 * Exception thrown when an unknown command is entered.
 */
public class InvalidCommandException extends RuntimeException {
    /**
     * Constructs a new InvalidCommandException with the specified detail message.
     * @param message The error message.
     */
    public InvalidCommandException(String message) {
        super(message);
    }
}