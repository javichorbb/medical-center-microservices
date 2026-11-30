package centromedico.MicroPaciente;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public Paciente grabar(Paciente p) {
        return repo.save(p);
    }

    public Paciente buscar(Long idPaciente) {
        return repo.findById(idPaciente).orElse(null);
    }

    public Paciente buscarPorDni(String dni) {
        return dni != null ? repo.findByDni(dni.trim()).orElse(null) : null;
    }

    public List<Paciente> listar() {
        return repo.findAll();
    }

    public Paciente actualizar(Long idPaciente, Paciente p) {
        Paciente actual = buscar(idPaciente);
        if (actual == null) {
            return null;
        }
        actual.setNombre(p.getNombre());
        actual.setDni(p.getDni());
        actual.setGenero(p.getGenero());
        actual.setTelefono(p.getTelefono());
        actual.setFechaNacimiento(p.getFechaNacimiento());
        return repo.save(actual);
    }

    public void eliminar(Long idPaciente) {
        repo.deleteById(idPaciente);
    }
}
