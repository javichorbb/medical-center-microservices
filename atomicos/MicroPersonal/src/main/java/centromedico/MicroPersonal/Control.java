package centromedico.MicroPersonal;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/personal")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Personal grabar(@RequestBody Personal p) {
        return servicio.grabar(p);
    }

    @PostMapping("/validar")
    public Personal validar(@RequestBody EntradaPersonal ent) {
        return servicio.validar(ent);
    }

    @GetMapping("/{id}")
    public Personal buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/dni/{dni}")
    public Personal buscarPorDni(@PathVariable String dni) {
        return servicio.buscarPorDni(dni);
    }

    @GetMapping("/listar")
    public List<Personal> listar() {
        return servicio.listar();
    }

    @PutMapping("/{id}")
    public Personal actualizar(@PathVariable Long id, @RequestBody Personal p) {
        return servicio.actualizar(id, p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
