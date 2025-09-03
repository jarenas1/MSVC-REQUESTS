package co.com.bancolombia.usecase.registerapplicaion;

import co.com.bancolombia.model.loanapplication.LoanApplication;
import reactor.core.publisher.Mono;

public interface IRegisterAplicationUseCase {
    Mono<LoanApplication> registerApplication(LoanApplication loanApplication);
    void validate(LoanApplication loanApplication);
}
