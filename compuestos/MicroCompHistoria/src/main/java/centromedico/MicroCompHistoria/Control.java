package centromedico.MicroCompHistoria;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/historia-compuesto")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Salida grabarHistoria(@RequestBody Entrada ent) {
        return servicio.grabarHistoria(ent);
    }

    @GetMapping("/buscar/{id}")
    public Salida verSalida(@PathVariable Long id) {
        return servicio.verSalida(id);
    }

    @GetMapping("/paciente/{idPaciente}")
    public Salida buscarPorPaciente(@PathVariable Long idPaciente) {
        return servicio.buscarPorPaciente(idPaciente);
    }

    @GetMapping("/listar")
    public List<Salida> listarTodas() {
        return servicio.listarTodas();
    }
}
