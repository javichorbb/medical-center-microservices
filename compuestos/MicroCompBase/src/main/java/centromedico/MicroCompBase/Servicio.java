package centromedico.MicroCompBase;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rt;

    // 1. PROCESO 1: PROGRAMACIÓN DE HORARIOS -> MicroCompProgramacionHorario
    public Object grabarProgramacion(Map<String, Object> ent) {
        return rt.postForObject("http://MicroCompProgramacionHorario/programacion-compuesto/grabar", ent, Object.class);
    }

    public Object agregarFranja(Map<String, Object> ent) {
        return rt.postForObject("http://MicroCompProgramacionHorario/programacion-compuesto/agregarFranja", ent, Object.class);
    }

    public Object quitarFranja(Long idFranja) {
        return rt.exchange(
                "http://MicroCompProgramacionHorario/programacion-compuesto/quitarFranja/" + idFranja,
                HttpMethod.DELETE,
                null,
                Object.class
        ).getBody();
    }

    public Object buscarProgramacion(Long id) {
        return rt.getForObject("http://MicroCompProgramacionHorario/programacion-compuesto/buscar/" + id, Object.class);
    }

    public List<?> listarProgramacionesPorEspecialidad(String especialidad) {
        return rt.getForObject("http://MicroCompProgramacionHorario/programacion-compuesto/especialidad/" + especialidad, List.class);
    }

    public List<?> listarProgramaciones() {
        return rt.getForObject("http://MicroCompProgramacionHorario/programacion-compuesto/listar", List.class);
    }

    // 2. PROCESO 2: SOLICITUD DE CITAS -> MicroCompCita
    public Object grabarCita(Map<String, Object> ent) {
        return rt.postForObject("http://MicroCompCita/cita-compuesto/grabar", ent, Object.class);
    }

    public Object buscarCita(Long id) {
        return rt.getForObject("http://MicroCompCita/cita-compuesto/buscar/" + id, Object.class);
    }

    public List<?> listarCitas() {
        return rt.getForObject("http://MicroCompCita/cita-compuesto/listar", List.class);
    }

    public List<?> listarEspecialidades() {
        return rt.getForObject("http://MicroCompCita/cita-compuesto/medicos/especialidades", List.class);
    }

    public List<?> listarMedicosPorEspecialidad(String especialidad) {
        return rt.getForObject("http://MicroCompCita/cita-compuesto/medicos/especialidad/" + especialidad, List.class);
    }

    // 3. PROCESO 3: ATENCIÓN MÉDICA -> MicroCompAtencion
    public List<?> agregarMedicamento(Map<String, Object> ent) {
        return rt.postForObject("http://MicroCompAtencion/atencion-compuesto/cesta-receta/agregar", ent, List.class);
    }

    public List<?> verCestaReceta() {
        return rt.getForObject("http://MicroCompAtencion/atencion-compuesto/cesta-receta", List.class);
    }

    public List<?> quitarMedicamento(Long idMedicamento) {
        rt.delete("http://MicroCompAtencion/atencion-compuesto/cesta-receta/quitar/" + idMedicamento);
        return verCestaReceta();
    }

    public List<?> agregarAnalisis(Map<String, Object> ent) {
        return rt.postForObject("http://MicroCompAtencion/atencion-compuesto/cesta-analisis/agregar", ent, List.class);
    }

    public List<?> verCestaAnalisis() {
        return rt.getForObject("http://MicroCompAtencion/atencion-compuesto/cesta-analisis", List.class);
    }

    public List<?> quitarAnalisis(Long idAnalisis) {
        rt.delete("http://MicroCompAtencion/atencion-compuesto/cesta-analisis/quitar/" + idAnalisis);
        return verCestaAnalisis();
    }

    public Object grabarAtencion(Map<String, Object> ent) {
        return rt.postForObject("http://MicroCompAtencion/atencion-compuesto/grabar", ent, Object.class);
    }

    public Object buscarAtencion(Long id) {
        return rt.getForObject("http://MicroCompAtencion/atencion-compuesto/buscar/" + id, Object.class);
    }

    public List<?> buscarAtencionesPorHistoria(Long idHistoria) {
        return rt.getForObject("http://MicroCompAtencion/atencion-compuesto/historia/" + idHistoria, List.class);
    }

    public List<?> listarAtenciones() {
        return rt.getForObject("http://MicroCompAtencion/atencion-compuesto/listar", List.class);
    }

    // 4. PROCESO 4: HISTORIA CLÍNICA -> MicroCompHistoria
    public Object grabarHistoria(Map<String, Object> ent) {
        return rt.postForObject("http://MicroCompHistoria/historia-compuesto/grabar", ent, Object.class);
    }

    public Object buscarHistoria(Long id) {
        return rt.getForObject("http://MicroCompHistoria/historia-compuesto/buscar/" + id, Object.class);
    }

    public Object buscarHistoriaPorPaciente(Long idPaciente) {
        return rt.getForObject("http://MicroCompHistoria/historia-compuesto/paciente/" + idPaciente, Object.class);
    }

    public List<?> listarHistorias() {
        return rt.getForObject("http://MicroCompHistoria/historia-compuesto/listar", List.class);
    }

    // 5. APOYO UI (Login y Catálogos para Frontend interactivo)
    public Object validarPersonal(Map<String, Object> ent) {
        return rt.postForObject("http://MicroPersonal/personal/validar", ent, Object.class);
    }

    public Object validarEnfermera(Map<String, Object> ent) {
        return rt.postForObject("http://MicroEnfermera/enfermeras/validar", ent, Object.class);
    }

    public List<?> listarMedicos() {
        return rt.getForObject("http://MicroMedico/medicos/listar", List.class);
    }

    public List<?> listarMedicamentos() {
        return rt.getForObject("http://MicroMedicamento/medicamentos/listar", List.class);
    }

    public List<?> listarAnalisis() {
        return rt.getForObject("http://MicroAnalisis/analisis/listar", List.class);
    }

    public Object buscarPacientePorDni(String dni) {
        return rt.getForObject("http://MicroPaciente/pacientes/dni/" + dni, Object.class);
    }
}
