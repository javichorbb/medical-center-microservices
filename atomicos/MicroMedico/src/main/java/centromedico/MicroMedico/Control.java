package centromedico.MicroMedico;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicos")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Medico grabar(@RequestBody Medico m) {
        return servicio.grabar(m);
    }

    @GetMapping("/{id}")
    public Medico buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/dni/{dni}")
    public Medico buscarPorDni(@PathVariable String dni) {
        return servicio.buscarPorDni(dni);
    }

    @GetMapping("/listar")
    public List<Medico> listar() {
        return servicio.listar();
    }

    @GetMapping("/especialidad/{especialidad}")
    public List<Medico> listarPorEspecialidad(@PathVariable String especialidad) {
        return servicio.listarPorEspecialidad(especialidad);
    }

    @GetMapping("/especialidades")
    public List<String> listarEspecialidades() {
        return servicio.listarEspecialidades();
    }

    @PutMapping("/{id}")
    public Medico actualizar(@PathVariable Long id, @RequestBody Medico m) {
        return servicio.actualizar(id, m);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
