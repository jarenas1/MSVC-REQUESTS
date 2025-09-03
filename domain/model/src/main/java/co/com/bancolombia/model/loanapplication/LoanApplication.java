package co.com.bancolombia.model.loanapplication;
import co.com.bancolombia.model.loantype.LoanType;
import co.com.bancolombia.model.requeststatus.RequestStatus;
import co.com.bancolombia.model.user.User;
import lombok.*;
//import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanApplication {
    private Long id;
    private User user;
    private BigDecimal amount;
    private Integer termMonths;
    private RequestStatus requestStatus;
    private LoanType loanType;
}
