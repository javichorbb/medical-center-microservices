package centromedico.MicroMedico;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface Repositorio extends JpaRepository<Medico, Long> {
    List<Medico> findByEspecialidad(String especialidad);
    Optional<Medico> findByDni(String dni);

    @Query("SELECT DISTINCT m.especialidad FROM Medico m")
    List<String> findDistinctEspecialidades();
}
