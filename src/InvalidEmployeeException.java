// Custom exception: our own "error type" for bad employee data.
// Topic: Exception Handling
public class InvalidEmployeeException extends Exception {
    public InvalidEmployeeException(String message) {
        super(message);
    }
}
