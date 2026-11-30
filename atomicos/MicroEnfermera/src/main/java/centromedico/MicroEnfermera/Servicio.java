package centromedico.MicroEnfermera;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public Enfermera grabar(Enfermera e) {
        return repo.save(e);
    }

    public Enfermera buscar(Long idEnfermera) {
        return repo.findById(idEnfermera).orElse(null);
    }

    public Enfermera buscarPorDni(String dni) {
        return dni != null ? repo.findByDni(dni.trim()).orElse(null) : null;
    }

    public List<Enfermera> listar() {
        return repo.findAll();
    }

    public Enfermera validar(EntradaEnfermera ent) {
        if (ent == null || ent.getDni() == null || ent.getPassword() == null) {
            return null;
        }
        return repo.findByDniAndPassword(ent.getDni().trim(), ent.getPassword()).orElse(null);
    }
}
