package arq.masivas.demo.infrastructure.adapter.output.persistence.repository;

import org.springframework.data.repository.CrudRepository;

import arq.masivas.demo.infrastructure.adapter.output.persistence.entity.QueueSpotEntity;

public interface QueueRepository extends CrudRepository<QueueSpotEntity, String> {
    
}
