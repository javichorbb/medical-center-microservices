package centromedico.MicroCompProgramacionHorario;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/programacion-compuesto")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/cesta-franja/agregar")
    public List<?> agregarFranjaCesta(@RequestBody Entrada ent) {
        return servicio.agregarFranjaCesta(ent);
    }

    @GetMapping("/cesta-franja")
    public List<?> verCestaFranja() {
        return servicio.verCestaFranja();
    }

    @DeleteMapping("/cesta-franja/quitar/{idFranja}")
    public List<?> quitarFranjaCesta(@PathVariable Long idFranja) {
        return servicio.quitarFranjaCesta(idFranja);
    }

    @PostMapping("/grabar")
    public Salida grabarProgramacion(@RequestBody Entrada ent) {
        return servicio.grabarProgramacion(ent);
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

    @PostMapping("/personal/validar")
    public Object validarPersonal(@RequestBody Map<String, Object> ent) {
        return servicio.validarPersonal(ent);
    }

    @GetMapping("/medicos")
    public List<?> listarMedicos() {
        return servicio.listarMedicos();
    }

    @GetMapping("/franjas")
    public List<?> listarCatalogoFranjas() {
        return servicio.listarCatalogoFranjas();
    }
}
