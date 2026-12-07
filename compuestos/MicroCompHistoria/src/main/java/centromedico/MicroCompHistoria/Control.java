package centromedico.MicroCompHistoria;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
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

    @PostMapping("/enfermera/validar")
    public Object validarEnfermera(@RequestBody Map<String, Object> ent) {
        return servicio.validarEnfermera(ent);
    }

    @GetMapping("/paciente/dni/{dni}")
    public Salida buscarPorDni(@PathVariable String dni) {
        return servicio.buscarPorDni(dni);
    }
}
