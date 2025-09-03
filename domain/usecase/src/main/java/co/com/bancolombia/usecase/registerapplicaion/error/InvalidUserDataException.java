package co.com.bancolombia.usecase.registerapplicaion.error;

public class InvalidUserDataException extends RuntimeException {
    public InvalidUserDataException(String message) {
        super(message);
    }
}
