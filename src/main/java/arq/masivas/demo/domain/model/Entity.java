package arq.masivas.demo.domain.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Entity {

    String id;
    String nombre;
    LocalDateTime momentoDeRegistro;

}
