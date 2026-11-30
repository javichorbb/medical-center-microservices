package centromedico.MicroCita;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public CitaMedica grabar(CitaMedica cita) {
        if (cita.getEstado() == null || cita.getEstado().isBlank()) {
            cita.setEstado("RESERVADA");
        }
        return repo.save(cita);
    }

    public CitaMedica buscar(Long idCita) {
        return repo.findById(idCita).orElse(null);
    }

    public List<CitaMedica> listar() {
        return repo.findAll();
    }

    public List<CitaMedica> listarPorPaciente(Long idPaciente) {
        return repo.findByIdPaciente(idPaciente);
    }

    public CitaMedica actualizarEstado(Long idCita, String estado) {
        CitaMedica actual = buscar(idCita);
        if (actual == null) {
            return null;
        }
        actual.setEstado(estado);
        return repo.save(actual);
    }

    public void eliminar(Long idCita) {
        repo.deleteById(idCita);
    }
}
