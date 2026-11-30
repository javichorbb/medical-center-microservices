package centromedico.MicroProgramacionHorario;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/programaciones")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public ProgramacionHorario grabar(@RequestBody ProgramacionHorario p) {
        return servicio.grabar(p);
    }

    @GetMapping("/{id}")
    public ProgramacionHorario buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/listar")
    public List<ProgramacionHorario> listar() {
        return servicio.listar();
    }

    @GetMapping("/medico/{idMedico}")
    public List<ProgramacionHorario> listarPorMedico(@PathVariable Long idMedico) {
        return servicio.listarPorMedico(idMedico);
    }

    @PutMapping("/{id}")
    public ProgramacionHorario actualizar(@PathVariable Long id, @RequestBody ProgramacionHorario p) {
        return servicio.actualizar(id, p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
