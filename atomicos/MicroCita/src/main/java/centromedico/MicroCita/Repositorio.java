package centromedico.MicroCita;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<CitaMedica, Long> {
    List<CitaMedica> findByIdHistoria(Long idHistoria);
}
