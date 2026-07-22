package arq.masivas.demo.infrastructure.adapter.input.rest;

import org.springframework.web.bind.annotation.RestController;

import arq.masivas.demo.application.port.output.QueueOutput;
import arq.masivas.demo.domain.model.QueueSpot;
import arq.masivas.demo.infrastructure.adapter.output.persistence.mapper.QueueMapper;
import arq.masivas.demo.infrastructure.adapter.output.persistence.repository.QueueRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequiredArgsConstructor
@RequestMapping("/queue")
public class QueueRestAdapter implements QueueOutput {

    private final QueueRepository queueRepository;
    private final QueueMapper queueMapper;

    @Override
    public Mono<QueueSpot> save(QueueSpot spot) {
        return Mono.fromCallable(() -> queueRepository.save(queueMapper.toQueueSpotEntity(spot)))
            .subscribeOn(Schedulers.boundedElastic())
            .map(queueMapper::toQueueSpotDomain);
    }

    @Override
    public Mono<QueueSpot> get() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get'");
    }

     
    
}

