package arq.masivas.demo.application.port.input;

import arq.masivas.demo.domain.model.Entity;

public interface DemoInput {

    Entity crearEntidad(String nombre);

}