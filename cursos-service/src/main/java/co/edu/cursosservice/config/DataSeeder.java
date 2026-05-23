package co.edu.cursosservice.config;

import co.edu.cursosservice.dto.CursoCreateDTO;
import co.edu.cursosservice.service.CursoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(CursoService service) {
        return args -> {
            // Se amplio la data del seeder para pruebas con docker
            if (service.listar().isEmpty()) {

                List<Map<String, Object>> estudiantes = List.of(
                        Map.of("codigo", "IS3-002", "nombre", "Ingenieria de Sofware III", "descripcion", "Curso base","creditos", 4, "docente", "Gabriel"),
                        Map.of("codigo", "SO-001", "nombre", "Sistemas Operacionales", "descripcion", "Curso base","creditos", 4, "docente", "Gillermo"),
                        Map.of("codigo", "DB2-001", "nombre", "Base de datos II", "descripcion", "Curso base","creditos", 4, "docente", "Jathinson"),
                        Map.of("codigo", "IS2-001", "nombre", "Ingenieria de Software II", "descripcion", "Curso base","creditos", 4, "docente", "Urbano"),
                        Map.of("codigo", "RC2-001", "nombre", "Redes de computador II", "descripcion", "Curso base","creditos", 4, "docente", "Gilberto")
                );

                for (Map<String, Object> datos : estudiantes) {
                    CursoCreateDTO curso = new CursoCreateDTO(
                            (String) datos.get("codigo"),
                            (String) datos.get("nombre"),
                            (String) datos.get("description"),
                            (Integer) datos.get("creditos"),
                            (String) datos.get("docente")
                    );
                    service.crear(curso);
                }
            }
        };
    }
}
