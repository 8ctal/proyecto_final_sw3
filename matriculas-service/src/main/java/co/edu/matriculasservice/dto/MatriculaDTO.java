package co.edu.matriculasservice.dto;

import java.time.LocalDate;

public record MatriculaDTO(
     Long id,
     Long estudianteId,
     Long cursoId,
     LocalDate fechaMatricula,
     String estado
){}
