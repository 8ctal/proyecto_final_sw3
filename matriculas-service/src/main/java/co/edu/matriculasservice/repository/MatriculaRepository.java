package co.edu.matriculasservice.repository;

import co.edu.matriculasservice.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    Optional<Matricula> findByEstudianteIdAndCursoIdAndEstado(Long estudianteId, Long cursoId, String estado);
}
