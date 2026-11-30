package centromedico.MicroPaciente;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByDni(String dni);
}
