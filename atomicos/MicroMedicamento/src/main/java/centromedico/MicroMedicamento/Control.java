package centromedico.MicroMedicamento;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicamentos")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public Medicamento grabar(@RequestBody Medicamento m) {
        return servicio.grabar(m);
    }

    @GetMapping("/{id}")
    public Medicamento buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/listar")
    public List<Medicamento> listar() {
        return servicio.listar();
    }
}
