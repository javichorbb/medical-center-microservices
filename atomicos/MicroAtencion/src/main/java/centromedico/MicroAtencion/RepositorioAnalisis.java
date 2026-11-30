package centromedico.MicroAtencion;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositorioAnalisis extends JpaRepository<DetalleAnalisis, DetalleAnalisisClave> {
    List<DetalleAnalisis> findByIdAtencion(Long idAtencion);
}
