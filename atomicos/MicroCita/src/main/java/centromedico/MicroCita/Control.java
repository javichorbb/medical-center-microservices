package centromedico.MicroCita;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/citas")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public CitaMedica grabar(@RequestBody CitaMedica cita) {
        return servicio.grabar(cita);
    }

    @GetMapping("/{id}")
    public CitaMedica buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/listar")
    public List<CitaMedica> listar() {
        return servicio.listar();
    }

    @GetMapping("/paciente/{idPaciente}")
    public List<CitaMedica> listarPorPaciente(@PathVariable Long idPaciente) {
        return servicio.listarPorPaciente(idPaciente);
    }

    @PutMapping("/{id}/estado/{estado}")
    public CitaMedica actualizarEstado(@PathVariable Long id, @PathVariable String estado) {
        return servicio.actualizarEstado(id, estado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
