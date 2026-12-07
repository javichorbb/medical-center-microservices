package centromedico.MicroCestaFranja;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class Repositorio {
    private final List<FranjaCesta> cesta = new ArrayList<>();

    public List<FranjaCesta> getCesta() {
        return cesta;
    }
}
