package deepsea.models;

public class DepthExceededException extends Exception {
    public DepthExceededException(String message) {
        super(message);
    }
}
