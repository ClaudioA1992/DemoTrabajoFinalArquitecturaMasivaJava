package arq.masivas.demo.infrastructure.adapter.output.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import arq.masivas.demo.infrastructure.adapter.output.persistence.entity.QueueSpotEntity;

public interface QueueRepository extends ReactiveCrudRepository<QueueSpotEntity, String> {
    
}
