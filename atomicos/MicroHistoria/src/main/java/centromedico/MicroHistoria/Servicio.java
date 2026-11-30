package centromedico.MicroHistoria;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public Historia grabar(Historia h) {
        if (h.getFechaApertura() == null) {
            h.setFechaApertura(LocalDate.now());
        }
        return repo.save(h);
    }

    public Historia buscar(Long idHistoria) {
        return repo.findById(idHistoria).orElse(null);
    }

    public Historia buscarPorPaciente(Long idPaciente) {
        return repo.findByIdPaciente(idPaciente).orElse(null);
    }

    public List<Historia> listar() {
        return repo.findAll();
    }
}
