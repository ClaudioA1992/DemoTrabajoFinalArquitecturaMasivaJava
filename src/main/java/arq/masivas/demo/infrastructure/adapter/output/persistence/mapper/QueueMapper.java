package arq.masivas.demo.infrastructure.adapter.output.persistence.mapper;

import org.springframework.stereotype.Component;

import arq.masivas.demo.domain.model.QueueSpot;
import arq.masivas.demo.infrastructure.adapter.output.persistence.entity.QueueSpotEntity;

@Component
public class QueueMapper {

    public QueueSpotEntity toQueueSpotEntity(QueueSpot queueSpot) {
        return QueueSpotEntity.builder()
                .id(queueSpot.getId())
                .nombre(queueSpot.getNombre())
                .momentoDeRegistro(queueSpot.getMomentoDeRegistro())
                .build();
    }

    public QueueSpot toQueueSpotDomain(QueueSpotEntity queueSpotEntity) {
        return new QueueSpot(
                queueSpotEntity.getNombre(),
                queueSpotEntity.getMomentoDeRegistro(),
                queueSpotEntity.getId()
        );
    }
    
}
