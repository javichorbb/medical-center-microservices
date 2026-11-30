package centromedico.MicroPersonal;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public Personal grabar(Personal p) {
        return repo.save(p);
    }

    public Personal buscar(Long idPersonal) {
        return repo.findById(idPersonal).orElse(null);
    }

    public Personal buscarPorDni(String dni) {
        return dni != null ? repo.findByDni(dni.trim()).orElse(null) : null;
    }

    public List<Personal> listar() {
        return repo.findAll();
    }

    public Personal validar(EntradaPersonal ent) {
        if (ent == null || ent.getDni() == null || ent.getPassword() == null) {
            return null;
        }
        return repo.findByDniAndPassword(ent.getDni().trim(), ent.getPassword()).orElse(null);
    }

    public Personal actualizar(Long idPersonal, Personal p) {
        Personal actual = buscar(idPersonal);
        if (actual == null) {
            return null;
        }
        actual.setNombre(p.getNombre());
        actual.setDni(p.getDni());
        if (p.getPassword() != null && !p.getPassword().isBlank()) {
            actual.setPassword(p.getPassword());
        }
        return repo.save(actual);
    }

    public void eliminar(Long idPersonal) {
        repo.deleteById(idPersonal);
    }
}
