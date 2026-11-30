package centromedico.MicroCompProgramacionHorario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/programacion-compuesto")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Salida grabarProgramacion(@RequestBody Entrada ent) {
        return servicio.grabarProgramacion(ent);
    }

    @PostMapping("/agregarFranja")
    public Salida agregarFranja(@RequestBody Entrada ent) {
        return servicio.agregarFranja(ent);
    }

    @DeleteMapping("/quitarFranja/{idFranja}")
    public Salida quitarFranja(@PathVariable Long idFranja) {
        return servicio.quitarFranja(idFranja);
    }

    @GetMapping("/buscar/{id}")
    public Salida verSalida(@PathVariable Long id) {
        return servicio.verSalida(id);
    }

    @GetMapping("/especialidad/{especialidad}")
    public List<Salida> listarPorEspecialidad(@PathVariable String especialidad) {
        return servicio.listarPorEspecialidad(especialidad);
    }

    @GetMapping("/listar")
    public List<Salida> listarTodas() {
        return servicio.listarTodas();
    }
}
