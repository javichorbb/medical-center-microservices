package centromedico.MicroMedico;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public Medico grabar(Medico m) {
        return repo.save(m);
    }

    public Medico buscar(Long idMedico) {
        return repo.findById(idMedico).orElse(null);
    }

    public Medico buscarPorDni(String dni) {
        return dni != null ? repo.findByDni(dni.trim()).orElse(null) : null;
    }

    public List<Medico> listar() {
        return repo.findAll();
    }

    public List<Medico> listarPorEspecialidad(String especialidad) {
        return repo.findByEspecialidad(especialidad);
    }

    public List<String> listarEspecialidades() {
        return repo.findDistinctEspecialidades();
    }

    public Medico actualizar(Long idMedico, Medico m) {
        Medico actual = buscar(idMedico);
        if (actual == null) {
            return null;
        }
        actual.setNombre(m.getNombre());
        actual.setDni(m.getDni());
        actual.setEspecialidad(m.getEspecialidad());
        return repo.save(actual);
    }

    public void eliminar(Long idMedico) {
        repo.deleteById(idMedico);
    }
}
