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

    @GetMapping("/programacion/{idProgramacion}")
    public List<FranjaHoraria> listarPorProgramacion(@PathVariable Long idProgramacion) {
        return servicio.listarPorProgramacion(idProgramacion);
    }

    @GetMapping("/disponibles/{idProgramacion}")
    public List<FranjaHoraria> listarDisponibles(@PathVariable Long idProgramacion) {
        return servicio.listarDisponibles(idProgramacion);
    }

    @PutMapping("/{id}/estado/{estado}")
    public FranjaHoraria actualizarEstado(@PathVariable Long id, @PathVariable String estado) {
        return servicio.actualizarEstado(id, estado);
    }

    @PutMapping("/{id}")
    public FranjaHoraria actualizar(@PathVariable Long id, @RequestBody FranjaHoraria f) {
        return servicio.actualizar(id, f);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
