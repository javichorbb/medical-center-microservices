package centromedico.MicroEnfermera;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<Enfermera, Long> {
    Optional<Enfermera> findByDniAndPassword(String dni, String password);
    Optional<Enfermera> findByDni(String dni);
}
