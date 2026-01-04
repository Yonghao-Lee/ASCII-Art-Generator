package ascii_exceptions;

/**
 * Exception thrown when a command is formatted incorrectly.
 */
public class CommandFormatException extends RuntimeException {
    /**
     * Constructs a new CommandFormatException with the specified detail message.
     * @param message The error message.
     */
    public CommandFormatException(String message) {
        super(message);
    }
}