package centromedico.MicroProgramacionHorario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public ProgramacionHorario grabar(ProgramacionHorario p) {
        if (p.getEstado() == null || p.getEstado().isBlank()) {
            p.setEstado("ACTIVO");
        }
        return repo.save(p);
    }

    public ProgramacionHorario buscar(Long idProgramacion) {
        return repo.findById(idProgramacion).orElse(null);
    }

    public List<ProgramacionHorario> listar() {
        return repo.findAll();
    }

    public List<ProgramacionHorario> listarPorMedico(Long idMedico) {
        return repo.findByIdMedico(idMedico);
    }

    public ProgramacionHorario actualizar(Long idProgramacion, ProgramacionHorario p) {
        ProgramacionHorario actual = buscar(idProgramacion);
        if (actual == null) {
            return null;
        }
        actual.setIdPersonal(p.getIdPersonal());
        actual.setIdMedico(p.getIdMedico());
        actual.setFecha(p.getFecha());
        actual.setConsultorio(p.getConsultorio());
        actual.setEstado(p.getEstado());
        return repo.save(actual);
    }

    public void eliminar(Long idProgramacion) {
        repo.deleteById(idProgramacion);
    }
}
