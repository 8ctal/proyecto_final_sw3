package co.edu.matriculasservice.dto;

public record CursoDTO(
     Long id,
     String codigo,
     String nombre,
     String descripcion,
     Integer creditos,
     String docenteResponsable
){}
