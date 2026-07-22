package arq.masivas.demo.infrastructure.adapter.output.persistence.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@RedisHash("QueueSpot")
@Data
@Builder
@AllArgsConstructor
public class QueueSpotEntity {

    @Id
    String id;
    String nombre;
    LocalDateTime momentoDeRegistro;
    
}
