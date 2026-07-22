package arq.masivas.demo.application.port.input;

import java.time.LocalDateTime;

import arq.masivas.demo.domain.model.QueueSpot;
import reactor.core.publisher.Mono;

public interface CreateEntityUseCase {

    Mono<QueueSpot> crearEntidad(String nombre, LocalDateTime momentoDeRegistro, String id);

}

