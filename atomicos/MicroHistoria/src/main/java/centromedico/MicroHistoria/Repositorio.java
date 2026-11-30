package centromedico.MicroHistoria;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<Historia, Long> {
    Optional<Historia> findByIdPaciente(Long idPaciente);
}
