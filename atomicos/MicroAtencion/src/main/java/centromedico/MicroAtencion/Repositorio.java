package centromedico.MicroAtencion;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repositorio extends JpaRepository<AtencionMedica, Long> {
    List<AtencionMedica> findByIdHistoria(Long idHistoria);
}
