package centromedico.MicroHistoria;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/historia")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Historia grabar(@RequestBody Historia h) {
        return servicio.grabar(h);
    }

    @GetMapping("/buscar/{idHistoria}")
    public Historia buscar(@PathVariable Long idHistoria) {
        return servicio.buscar(idHistoria);
    }

    @GetMapping("/paciente/{idPaciente}")
    public Historia buscarPorPaciente(@PathVariable Long idPaciente) {
        return servicio.buscarPorPaciente(idPaciente);
    }

    @GetMapping("/listar")
    public List<Historia> listar() {
        return servicio.listar();
    }
}
