package co.com.bancolombia.usecase.registerapplicaion.error;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String message) {
        super(message);
    }
}
