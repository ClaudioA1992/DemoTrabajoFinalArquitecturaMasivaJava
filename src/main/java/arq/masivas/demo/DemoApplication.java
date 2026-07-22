package arq.masivas.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import arq.masivas.demo.domain.model.QueueSpot;
import arq.masivas.demo.domain.service.QueueService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

	}

	@Bean
	CommandLineRunner cargarEntidades(QueueService queueService) {
		return args -> {
			for (int i = 0; i < 5_000_000; i++) {
				String nombre = "Entidad " + (i + 1);
				String id = String.valueOf(i + 1);
				queueService.crearEntidad(nombre, null, id).block();
			}
		};
	}

	@Bean
	CommandLineRunner cargarEntidades(QueueService queueService) {
		return args -> {
			for (int i = 0; i < 5_000_000; i++) {
				String nombre = "Entidad " + (i + 1);
				String id = String.valueOf(i + 1);
				QueueSpot spot = queueService.obtenerEntidad(i + 1).block();
				System.out.println("Entidad obtenida: " + spot);
			}
		};
	}

}

