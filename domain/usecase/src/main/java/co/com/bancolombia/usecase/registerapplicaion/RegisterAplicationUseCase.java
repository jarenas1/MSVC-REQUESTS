package co.com.bancolombia.usecase.registerapplicaion;

import co.com.bancolombia.model.loanapplication.LoanApplication;
import co.com.bancolombia.usecase.registerapplicaion.error.InvalidUserDataException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class RegisterAplicationUseCase implements IRegisterAplicationUseCase {

    //inyectar repos


    @Override
    public Mono<LoanApplication> registerApplication(LoanApplication loanApplication) {
        return null;
    }

    @Override
    public void validate(LoanApplication loanApplication) {
        if (loanApplication.getUser().getIdentificationNumber() == null || loanApplication.getUser().getIdentificationNumber().isEmpty()) {
            throw new InvalidUserDataException("User identification number is required");
        }

        if (loanApplication.getAmount() == null || loanApplication.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidUserDataException("Amount must be greater than zero");
        }

        if (loanApplication.getTermMonths() == null || loanApplication.getTermMonths() <= 0) {
            throw new InvalidUserDataException("Term in months must be greater than zero");
        }
    }
}
