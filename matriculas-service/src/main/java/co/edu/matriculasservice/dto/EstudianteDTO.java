package co.edu.matriculasservice.dto;

public record EstudianteDTO (
     Long id,
     String nombre,
     String apellido,
     String email,
     Integer edad
){}
