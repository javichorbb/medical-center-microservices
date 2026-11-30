package centromedico.MicroEnfermera;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enfermeras")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Enfermera grabar(@RequestBody Enfermera e) {
        return servicio.grabar(e);
    }

    @PostMapping("/validar")
    public Enfermera validar(@RequestBody EntradaEnfermera ent) {
        return servicio.validar(ent);
    }

    @GetMapping("/{id}")
    public Enfermera buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/dni/{dni}")
    public Enfermera buscarPorDni(@PathVariable String dni) {
        return servicio.buscarPorDni(dni);
    }

    @GetMapping("/listar")
    public List<Enfermera> listar() {
        return servicio.listar();
    }
}
