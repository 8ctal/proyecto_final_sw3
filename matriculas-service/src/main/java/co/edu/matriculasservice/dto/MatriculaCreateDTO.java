package co.edu.matriculasservice.dto;

import jakarta.validation.constraints.NotNull;

public record MatriculaCreateDTO(
    @NotNull
    Long estudianteId,
    @NotNull
    Long cursoId
){}
