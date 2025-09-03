package co.com.bancolombia.usecase.registerapplicaion.error;

public class LoanTypeNotFoundException extends RuntimeException{
    public LoanTypeNotFoundException(String message) {
        super(message);
    }
}
