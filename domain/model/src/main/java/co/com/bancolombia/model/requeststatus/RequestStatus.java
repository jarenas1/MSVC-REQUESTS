package co.com.bancolombia.model.requeststatus;
import lombok.*;
//import lombok.NoArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class RequestStatus {
    private Long id;
    private String name;
    private String description;
}
