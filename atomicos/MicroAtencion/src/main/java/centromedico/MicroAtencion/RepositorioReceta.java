package centromedico.MicroAtencion;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioReceta extends JpaRepository<DetalleReceta, DetalleRecetaClave> {
    List<DetalleReceta> findByIdAtencion(Long idAtencion);
}
