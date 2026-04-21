package ua.university;

public class StepValidationException extends RuntimeException {
    public StepValidationException(String message) {
        super(message);
    }

    public StepValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}