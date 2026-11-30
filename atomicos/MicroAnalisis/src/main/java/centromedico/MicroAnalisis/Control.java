package centromedico.MicroAnalisis;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analisis")
public class Control {

    @Autowired
    private Servicio servicio;

    @PostMapping("/grabar")
    public AnalisisClinico grabar(@RequestBody AnalisisClinico a) {
        return servicio.grabar(a);
    }

    @GetMapping("/{id}")
    public AnalisisClinico buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @GetMapping("/listar")
    public List<AnalisisClinico> listar() {
        return servicio.listar();
    }
}
