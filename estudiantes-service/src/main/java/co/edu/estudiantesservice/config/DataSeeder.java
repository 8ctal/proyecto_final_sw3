package co.edu.estudiantesservice.config;

import co.edu.estudiantesservice.dto.EstudianteCreateDTO;
import co.edu.estudiantesservice.service.EstudianteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(EstudianteService service) {
        // Se midifico el seed para pruebas con docker
        return args -> {
            if (service.listar().isEmpty()) {
                // Crea un mapa de estudiantes
                List<Map<String, Object>> estudiantes = List.of(
                        Map.of("nombre", "yukino", "apellido", "miyazawa", "email", "yukino@correo.edu", "edad", 15),
                        Map.of("nombre", "lain", "apellido", "iwakura", "email", "lain@correo.edu", "edad", 14),
                        Map.of("nombre", "neia", "apellido", "barajas", "email", "neia@correo.edu", "edad", 16),
                        Map.of("nombre", "kirusu", "apellido", "makise", "email", "kirisu@correo.edu", "edad", 18),
                        Map.of("nombre", "mako", "apellido", "mankanshoko", "email", "mako@correo.edu", "edad", 17),
                        Map.of("nombre", "yuko", "apellido", "ichihara", "email", "yuko@correo.edu", "edad", 23)

                );

                // Iterar sobre el mapa para crear los estudiantes
                for (Map<String, Object> datos : estudiantes) {
                    EstudianteCreateDTO estudiante = new EstudianteCreateDTO(
                            (String) datos.get("nombre"),
                            (String) datos.get("apellido"),
                            (String) datos.get("email"),
                            (Integer) datos.get("edad")
                    );
                    service.crear(estudiante);

                }
            }
        };
    }

}
