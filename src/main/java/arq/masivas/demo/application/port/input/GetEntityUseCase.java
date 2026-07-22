package arq.masivas.demo.application.port.input;

import arq.masivas.demo.domain.model.QueueSpot;
import reactor.core.publisher.Mono;

public interface GetEntityUseCase {

        Mono<QueueSpot> obtenerEntidad(int id);
    
}

