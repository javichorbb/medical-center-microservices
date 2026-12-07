package centromedico.MicroCestaFranja;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cesta-franja")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/agregar")
    public List<FranjaCesta> agregar(@RequestBody FranjaCesta item) {
        return servicio.agregar(item);
    }

    @DeleteMapping("/quitar/{idFranja}")
    public List<FranjaCesta> quitar(@PathVariable Long idFranja) {
        return servicio.quitar(idFranja);
    }

    @GetMapping("/listar")
    public List<FranjaCesta> listar() {
        return servicio.listar();
    }

    @DeleteMapping("/limpiar")
    public void limpiar() {
        servicio.limpiar();
    }
}
