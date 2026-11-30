package centromedico.MicroPaciente;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pacientes")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Paciente grabar(@RequestBody Paciente p) {
        return servicio.grabar(p);
    }

    @GetMapping("/{id}")
    public Paciente buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/dni/{dni}")
    public Paciente buscarPorDni(@PathVariable String dni) {
        return servicio.buscarPorDni(dni);
    }

    @GetMapping("/listar")
    public List<Paciente> listar() {
        return servicio.listar();
    }

    @PutMapping("/{id}")
    public Paciente actualizar(@PathVariable Long id, @RequestBody Paciente p) {
        return servicio.actualizar(id, p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
