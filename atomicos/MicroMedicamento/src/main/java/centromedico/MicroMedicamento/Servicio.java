package centromedico.MicroMedicamento;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public Medicamento grabar(Medicamento m) {
        return repo.save(m);
    }

    public Medicamento buscar(Long idMedicamento) {
        return repo.findById(idMedicamento).orElse(null);
    }

    public List<Medicamento> listar() {
        return repo.findAll();
    }
}
