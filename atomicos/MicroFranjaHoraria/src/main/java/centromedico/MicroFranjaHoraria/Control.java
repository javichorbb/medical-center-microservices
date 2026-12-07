package centromedico.MicroFranjaHoraria;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/franjas")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public FranjaHoraria grabar(@RequestBody FranjaHoraria f) {
        return servicio.grabar(f);
    }

    @GetMapping("/{id}")
    public FranjaHoraria buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/listar")
    public List<FranjaHoraria> listar() {
        return servicio.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
