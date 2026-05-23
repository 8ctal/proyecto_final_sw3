package co.edu.estudiantesservice.dto;

// Se cambio clase por un record
public record EstudianteDTO(
        Long id,
        String nombre,
        String apellido,
        String email,
        Integer edad
){}
