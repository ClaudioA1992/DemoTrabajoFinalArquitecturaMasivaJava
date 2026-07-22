package arq.masivas.demo.domain.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class QueueSpot {

    String id;
    String nombre;
    LocalDateTime momentoDeRegistro;

    public QueueSpot(String nombre, LocalDateTime momentoDeRegistro, String id) {
        this.nombre = nombre;
        this.momentoDeRegistro = momentoDeRegistro;
        this.id = id;
    }

}

