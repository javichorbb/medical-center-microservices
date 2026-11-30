package centromedico.MicroFranjaHoraria;

import java.time.Duration;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    private void validarIntervalo(FranjaHoraria f) {
        if (f == null || f.getIdProgramacion() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El idProgramacion es obligatorio");
        }
        if (f.getHoraInicio() == null || f.getHoraFin() == null || !f.getHoraFin().isAfter(f.getHoraInicio())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La horaFin debe ser posterior a horaInicio");
        }
        long minutos = Duration.between(f.getHoraInicio(), f.getHoraFin()).toMinutes();
        if (minutos > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El intervalo máximo permitido es de 20 minutos");
        }
    }

    private void validarSinTraslape(FranjaHoraria nueva, Long idExcluir) {
        List<FranjaHoraria> existentes = repo.findByIdProgramacion(nueva.getIdProgramacion());
        for (FranjaHoraria ex : existentes) {
            if (idExcluir != null && idExcluir.equals(ex.getIdFranja())) {
                continue;
            }
            // Hay choque si nuevaInicio < existenteFin && nuevaFin > existenteInicio
            if (nueva.getHoraInicio().isBefore(ex.getHoraFin())
                    && nueva.getHoraFin().isAfter(ex.getHoraInicio())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La franja " + nueva.getHoraInicio() + "-" + nueva.getHoraFin()
                                + " se traslapa con la franja existente "
                                + ex.getHoraInicio() + "-" + ex.getHoraFin()
                );
            }
        }
    }

    public FranjaHoraria grabar(FranjaHoraria f) {
        validarIntervalo(f);
        validarSinTraslape(f, null);
        if (f.getEstado() == null || f.getEstado().isBlank()) {
            f.setEstado("DISPONIBLE");
        }
        return repo.save(f);
    }

    public FranjaHoraria buscar(Long idFranja) {
        return repo.findById(idFranja).orElse(null);
    }

    public List<FranjaHoraria> listar() {
        return repo.findAll();
    }

    public List<FranjaHoraria> listarPorProgramacion(Long idProgramacion) {
        return repo.findByIdProgramacion(idProgramacion);
    }

    public List<FranjaHoraria> listarDisponibles(Long idProgramacion) {
        return repo.findByIdProgramacionAndEstado(idProgramacion, "DISPONIBLE");
    }

    public FranjaHoraria actualizarEstado(Long idFranja, String estado) {
        FranjaHoraria actual = buscar(idFranja);
        if (actual == null) {
            return null;
        }
        actual.setEstado(estado);
        return repo.save(actual);
    }

    public FranjaHoraria actualizar(Long idFranja, FranjaHoraria f) {
        FranjaHoraria actual = buscar(idFranja);
        if (actual == null) {
            return null;
        }
        validarIntervalo(f);
        validarSinTraslape(f, idFranja);
        actual.setIdProgramacion(f.getIdProgramacion());
        actual.setHoraInicio(f.getHoraInicio());
        actual.setHoraFin(f.getHoraFin());
        actual.setEstado(f.getEstado());
        return repo.save(actual);
    }

    public void eliminar(Long idFranja) {
        repo.deleteById(idFranja);
    }
}
