package ascii_exceptions;

/**
 * Exception thrown when the resolution boundaries are exceeded.
 */
public class ResolutionStateException extends RuntimeException {
    /**
     * Constructs a new ResolutionStateException with the specified detail message.
     * @param message The error message.
     */
    public ResolutionStateException(String message) {
        super(message);
    }
}