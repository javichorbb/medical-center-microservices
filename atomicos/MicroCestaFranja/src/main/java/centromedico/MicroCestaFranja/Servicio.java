package centromedico.MicroCestaFranja;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Servicio {

    @Autowired
    private Repositorio repo;

    public List<FranjaCesta> agregar(FranjaCesta item) {
        List<FranjaCesta> cesta = repo.getCesta();
        cesta.removeIf(f -> f.getIdFranja() != null && f.getIdFranja().equals(item.getIdFranja()));
        cesta.add(item);
        return cesta;
    }

    public List<FranjaCesta> quitar(Long idFranja) {
        List<FranjaCesta> cesta = repo.getCesta();
        cesta.removeIf(f -> f.getIdFranja() != null && f.getIdFranja().equals(idFranja));
        return cesta;
    }

    public List<FranjaCesta> listar() {
        return repo.getCesta();
    }

    public void limpiar() {
        repo.getCesta().clear();
    }
}
