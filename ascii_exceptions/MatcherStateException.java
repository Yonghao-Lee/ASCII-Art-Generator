package ascii_exceptions;

/**
 * Exception thrown when the character matcher is in an invalid state.
 */
public class MatcherStateException extends RuntimeException {
    /**
     * Constructs a new MatcherStateException with the specified detail message.
     * @param message The error message.
     */
    public MatcherStateException(String message) {
        super(message);
    }
}