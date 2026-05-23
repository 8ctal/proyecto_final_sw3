package co.edu.cursosservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CursoCreateDTO(

    @NotBlank
    String codigo,

    @NotBlank
    String nombre,

    String descripcion,

    @Min(1)
    Integer
    creditos,

    @NotBlank
    String docenteResponsable
){}
