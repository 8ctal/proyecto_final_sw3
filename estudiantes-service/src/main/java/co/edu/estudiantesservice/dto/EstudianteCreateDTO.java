package co.edu.estudiantesservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

// Se cambio de una class a un record ya que no se se modifica este dto
public record EstudianteCreateDTO(
    @NotBlank
    String nombre,

    @NotBlank
    String apellido,

    @Email
    @NotBlank
    String email,

    @Min(14)
    Integer edad
){}
