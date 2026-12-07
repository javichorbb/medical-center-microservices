package centromedico.MicroProgramacionHorario;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioDetalle extends JpaRepository<DetalleProgramacion, DetalleProgramacionClave> {
    List<DetalleProgramacion> findByIdProgramacion(Long idProgramacion);
}
