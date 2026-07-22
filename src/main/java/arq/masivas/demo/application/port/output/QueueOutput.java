package arq.masivas.demo.application.port.output;

import arq.masivas.demo.domain.model.QueueSpot;

import reactor.core.publisher.Mono;

public interface QueueOutput {

    Mono<QueueSpot> save(QueueSpot spot);

    Mono<QueueSpot> get(int id);
    
}

