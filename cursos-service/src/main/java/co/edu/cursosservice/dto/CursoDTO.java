package co.edu.cursosservice.dto;

public record CursoDTO(

    Long id,
    String codigo,
    String nombre,
    String descripcion,
    Integer creditos,
    String docenteResponsable
){}
