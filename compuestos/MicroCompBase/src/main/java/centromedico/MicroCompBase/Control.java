package centromedico.MicroCompBase;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/base-compuesto")
public class Control {

    @Autowired
    private Servicio servicio;

    // 1. PROCESO 1: PROGRAMACIÓN DE HORARIOS
    @PostMapping("/programacion/grabar")
    public Object grabarProgramacion(@RequestBody Map<String, Object> ent) {
        return servicio.grabarProgramacion(ent);
    }

    @PostMapping("/programacion/agregarFranja")
    public Object agregarFranja(@RequestBody Map<String, Object> ent) {
        return servicio.agregarFranja(ent);
    }

    @DeleteMapping("/programacion/quitarFranja/{idFranja}")
    public Object quitarFranja(@PathVariable Long idFranja) {
        return servicio.quitarFranja(idFranja);
    }

    @GetMapping("/programacion/buscar/{id}")
    public Object buscarProgramacion(@PathVariable Long id) {
        return servicio.buscarProgramacion(id);
    }

    @GetMapping("/programacion/especialidad/{especialidad}")
    public List<?> listarProgramacionesPorEspecialidad(@PathVariable String especialidad) {
        return servicio.listarProgramacionesPorEspecialidad(especialidad);
    }

    @GetMapping("/programacion/listar")
    public List<?> listarProgramaciones() {
        return servicio.listarProgramaciones();
    }

    // 2. PROCESO 2: SOLICITUD DE CITAS
    @PostMapping("/cita/grabar")
    public Object grabarCita(@RequestBody Map<String, Object> ent) {
        return servicio.grabarCita(ent);
    }

    @GetMapping("/cita/buscar/{id}")
    public Object buscarCita(@PathVariable Long id) {
        return servicio.buscarCita(id);
    }

    @GetMapping("/cita/listar")
    public List<?> listarCitas() {
        return servicio.listarCitas();
    }

    @GetMapping("/cita/medicos/especialidades")
    public List<?> listarEspecialidades() {
        return servicio.listarEspecialidades();
    }

    @GetMapping("/cita/medicos/especialidad/{especialidad}")
    public List<?> listarMedicosPorEspecialidad(@PathVariable String especialidad) {
        return servicio.listarMedicosPorEspecialidad(especialidad);
    }

    // 3. PROCESO 3: ATENCIÓN MÉDICA
    @PostMapping("/atencion/cesta-receta/agregar")
    public List<?> agregarMedicamento(@RequestBody Map<String, Object> ent) {
        return servicio.agregarMedicamento(ent);
    }

    @GetMapping("/atencion/cesta-receta")
    public List<?> verCestaReceta() {
        return servicio.verCestaReceta();
    }

    @DeleteMapping("/atencion/cesta-receta/quitar/{idMedicamento}")
    public List<?> quitarMedicamento(@PathVariable Long idMedicamento) {
        return servicio.quitarMedicamento(idMedicamento);
    }

    @PostMapping("/atencion/cesta-analisis/agregar")
    public List<?> agregarAnalisis(@RequestBody Map<String, Object> ent) {
        return servicio.agregarAnalisis(ent);
    }

    @GetMapping("/atencion/cesta-analisis")
    public List<?> verCestaAnalisis() {
        return servicio.verCestaAnalisis();
    }

    @DeleteMapping("/atencion/cesta-analisis/quitar/{idAnalisis}")
    public List<?> quitarAnalisis(@PathVariable Long idAnalisis) {
        return servicio.quitarAnalisis(idAnalisis);
    }

    @PostMapping("/atencion/grabar")
    public Object grabarAtencion(@RequestBody Map<String, Object> ent) {
        return servicio.grabarAtencion(ent);
    }

    @GetMapping("/atencion/buscar/{id}")
    public Object buscarAtencion(@PathVariable Long id) {
        return servicio.buscarAtencion(id);
    }

    @GetMapping("/atencion/historia/{idHistoria}")
    public List<?> buscarAtencionesPorHistoria(@PathVariable Long idHistoria) {
        return servicio.buscarAtencionesPorHistoria(idHistoria);
    }

    @GetMapping("/atencion/listar")
    public List<?> listarAtenciones() {
        return servicio.listarAtenciones();
    }

    // 4. PROCESO 4: HISTORIA CLÍNICA
    @PostMapping("/historia/grabar")
    public Object grabarHistoria(@RequestBody Map<String, Object> ent) {
        return servicio.grabarHistoria(ent);
    }

    @GetMapping("/historia/buscar/{id}")
    public Object buscarHistoria(@PathVariable Long id) {
        return servicio.buscarHistoria(id);
    }

    @GetMapping("/historia/paciente/{idPaciente}")
    public Object buscarHistoriaPorPaciente(@PathVariable Long idPaciente) {
        return servicio.buscarHistoriaPorPaciente(idPaciente);
    }

    @GetMapping("/historia/listar")
    public List<?> listarHistorias() {
        return servicio.listarHistorias();
    }

    // 5. APOYO UI (Login y Catálogos para Frontend interactivo)
    @PostMapping("/personal/validar")
    public Object validarPersonal(@RequestBody Map<String, Object> ent) {
        return servicio.validarPersonal(ent);
    }

    @PostMapping("/enfermera/validar")
    public Object validarEnfermera(@RequestBody Map<String, Object> ent) {
        return servicio.validarEnfermera(ent);
    }

    @GetMapping("/medicos")
    public List<?> listarMedicos() {
        return servicio.listarMedicos();
    }

    @GetMapping("/medicamentos")
    public List<?> listarMedicamentos() {
        return servicio.listarMedicamentos();
    }

    @GetMapping("/analisis")
    public List<?> listarAnalisis() {
        return servicio.listarAnalisis();
    }

    @GetMapping("/paciente/dni/{dni}")
    public Object buscarPacientePorDni(@PathVariable String dni) {
        return servicio.buscarPacientePorDni(dni);
    }
}
