package arq.masivas.demo.domain.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import arq.masivas.demo.application.port.input.CreateEntityUseCase;
import arq.masivas.demo.application.port.input.GetEntityUseCase;
import arq.masivas.demo.application.port.output.QueueOutput;
import arq.masivas.demo.domain.model.QueueSpot;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class QueueService implements CreateEntityUseCase, GetEntityUseCase {

    private final QueueOutput demoOutput;

    @Override
    public Mono<QueueSpot> crearEntidad(String nombre, LocalDateTime momentoDeRegistro, String id) {
        QueueSpot spot = new QueueSpot(nombre, momentoDeRegistro, id);
        return demoOutput.save(spot);
    }

    @Override
    public Mono<QueueSpot> obtenerEntidad(int id) {
        return demoOutput.get(id);
    }
	
}

