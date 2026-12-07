package centromedico.MicroFranjaHoraria;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Servicio implements CommandLineRunner {

    @Autowired
    private Repositorio repo;

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            LocalTime t = LocalTime.of(8, 0);
            LocalTime limite = LocalTime.of(22, 0);
            while (t.isBefore(limite)) {
                LocalTime fin = t.plusMinutes(20);
                repo.save(new FranjaHoraria(null, t, fin));
                t = fin;
            }
        }
    }

    private void validarIntervalo(FranjaHoraria f) {
        if (f == null || f.getHoraInicio() == null || f.getHoraFin() == null || !f.getHoraFin().isAfter(f.getHoraInicio())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La horaFin debe ser posterior a horaInicio");
        }
        long minutos = Duration.between(f.getHoraInicio(), f.getHoraFin()).toMinutes();
        if (minutos > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El intervalo máximo permitido es de 20 minutos");
        }
    }

    public FranjaHoraria grabar(FranjaHoraria f) {
        validarIntervalo(f);
        return repo.save(f);
    }

    public FranjaHoraria buscar(Long idFranja) {
        return repo.findById(idFranja).orElse(null);
    }

    public List<FranjaHoraria> listar() {
        return repo.findAll();
    }

    public void eliminar(Long idFranja) {
        repo.deleteById(idFranja);
    }
}
