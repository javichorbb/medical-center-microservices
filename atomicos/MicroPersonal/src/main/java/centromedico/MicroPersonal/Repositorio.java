package centromedico.MicroPersonal;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<Personal, Long> {
    Optional<Personal> findByDniAndPassword(String dni, String password);
    Optional<Personal> findByDni(String dni);
}
