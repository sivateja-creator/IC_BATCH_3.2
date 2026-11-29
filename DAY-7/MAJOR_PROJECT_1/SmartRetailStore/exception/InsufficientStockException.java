package exception;

/** Thrown when the requested quantity is more than the available stock. */
public class InsufficientStockException extends Exception {
    private static final long serialVersionUID = 1L;

    public InsufficientStockException(String message) {
        super(message);
    }
}
