package co.edu.estudiantesservice.util;

import co.edu.estudiantesservice.dto.EstudianteCreateDTO;

public class EstudianteSanitizer {

    // Método para sanitizar un estudiante muy basico solo para que no entren mayusculas ala db
    public static EstudianteCreateDTO sanitize(EstudianteCreateDTO estudiante) {
        String nombre = sanitizeNombre(estudiante.nombre());
        String apellido = sanitizeApellido(estudiante.apellido());
        String email = sanitizeEmail(estudiante.email());

        return new EstudianteCreateDTO(
                nombre,
                apellido,
                email,
                estudiante.edad());
    }

    private static String sanitizeNombre(String nombre) {
        return nombre.strip().toLowerCase();
    }

    private static String sanitizeApellido(String apellido) {
        return apellido.strip().toLowerCase();
    }

    private static String sanitizeEmail(String email) {
        return email.strip().toLowerCase();
    }

}
