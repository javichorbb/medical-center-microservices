package centromedico.MicroCompCita;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/cita-compuesto")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Salida grabarCita(@RequestBody Entrada ent) {
        return servicio.grabarCita(ent);
    }

    @GetMapping("/buscar/{id}")
    public Salida verSalida(@PathVariable Long id) {
        return servicio.verSalida(id);
    }

    @GetMapping("/listar")
    public List<Salida> listarTodas() {
        return servicio.listarTodas();
    }

    @GetMapping("/medicos/especialidades")
    public List<String> listarEspecialidades() {
        return servicio.listarEspecialidades();
    }

    @GetMapping("/medicos/especialidad/{especialidad}")
    public List<Medico> listarMedicosPorEspecialidad(@PathVariable String especialidad) {
        return servicio.listarMedicosPorEspecialidad(especialidad);
    }

    @GetMapping("/paciente/dni/{dni}")
    public Map<String, Object> buscarPacientePorDni(@PathVariable String dni) {
        return servicio.buscarPacientePorDni(dni);
    }
}
