package centromedico.MicroProgramacionHorario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    @Autowired
    private RepositorioDetalle repoDetalle;

    public ProgramacionHorario grabar(ProgramacionEntrada ent) {
        String est = (ent.getEstado() == null || ent.getEstado().isBlank()) ? "ACTIVO" : ent.getEstado();
        ProgramacionHorario p = new ProgramacionHorario(
                null,
                ent.getIdPersonal(),
                ent.getIdMedico(),
                ent.getFecha(),
                ent.getConsultorio(),
                est
        );
        ProgramacionHorario guardada = repo.save(p);
        if (ent.getDetalles() != null) {
            for (DetalleProgramacion d : ent.getDetalles()) {
                if (d.getIdFranja() != null) {
                    String detEst = (d.getEstado() == null || d.getEstado().isBlank()) ? "DISPONIBLE" : d.getEstado();
                    repoDetalle.save(new DetalleProgramacion(guardada.getIdProgramacion(), d.getIdFranja(), detEst));
                }
            }
        }
        return guardada;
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

    public List<DetalleProgramacion> listarDetalles(Long idProgramacion) {
        return repoDetalle.findByIdProgramacion(idProgramacion);
    }

    public DetalleProgramacion buscarDetalle(Long idProgramacion, Long idFranja) {
        return repoDetalle.findById(new DetalleProgramacionClave(idProgramacion, idFranja)).orElse(null);
    }

    public DetalleProgramacion actualizarEstadoFranja(Long idProgramacion, Long idFranja, String estado) {
        DetalleProgramacion det = buscarDetalle(idProgramacion, idFranja);
        if (det == null) {
            if (buscar(idProgramacion) == null) {
                return null;
            }
            det = new DetalleProgramacion(idProgramacion, idFranja, estado);
        } else {
            det.setEstado(estado);
        }
        return repoDetalle.save(det);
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
        repoDetalle.deleteAll(repoDetalle.findByIdProgramacion(idProgramacion));
        repo.deleteById(idProgramacion);
    }
}
