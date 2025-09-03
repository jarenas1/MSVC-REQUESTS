package co.com.bancolombia.model.requeststatus.gateways;

import co.com.bancolombia.model.requeststatus.RequestStatus;
import reactor.core.publisher.Mono;

public interface RequestStatusRepository {
    Mono<RequestStatus> findByName(String name);
}
