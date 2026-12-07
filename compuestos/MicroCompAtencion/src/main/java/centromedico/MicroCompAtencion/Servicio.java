package centromedico.MicroCompAtencion;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rt;

    public List<?> listarMedicamentos() {
        List<?> res = rt.getForObject("http://MicroMedicamento/medicamentos/listar", List.class);
        return res != null ? res : List.of();
    }

    public List<?> listarAnalisis() {
        List<?> res = rt.getForObject("http://MicroAnalisis/analisis/listar", List.class);
        return res != null ? res : List.of();
    }

    public List<MedicamentoCesta> agregarMedicamento(Entrada ent) {
        if (ent == null || ent.getIdMedicamento() == null || ent.getIdMedicamento() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código de medicamento inválido");
        }
        Medicamento med = buscarMedicamento(ent.getIdMedicamento());
        if (med == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El medicamento no existe: " + ent.getIdMedicamento());
        }
        MedicamentoCesta item = new MedicamentoCesta(
                ent.getIdMedicamento(), med.getNombre(), med.getPresentacion(), ent.getDosis(), ent.getCantidad());
        MedicamentoCesta[] res = rt.postForObject("http://MicroCestaReceta/cesta-receta/agregar", item, MedicamentoCesta[].class);
        return res != null ? Arrays.asList(res) : List.of();
    }

    public List<MedicamentoCesta> verCestaReceta() {
        try {
            MedicamentoCesta[] res = rt.getForObject("http://MicroCestaReceta/cesta-receta/listar", MedicamentoCesta[].class);
            return res != null ? Arrays.asList(res) : List.of();
        } catch (RestClientException ex) {
            return List.of();
        }
    }

    public List<MedicamentoCesta> quitarMedicamento(Long idMedicamento) {
        rt.delete("http://MicroCestaReceta/cesta-receta/quitar/" + idMedicamento);
        return verCestaReceta();
    }

    public List<AnalisisCesta> agregarAnalisis(Entrada ent) {
        if (ent == null || ent.getIdAnalisis() == null || ent.getIdAnalisis() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código de análisis inválido");
        }
        AnalisisClinico ana = buscarAnalisis(ent.getIdAnalisis());
        if (ana == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El análisis no existe: " + ent.getIdAnalisis());
        }
        AnalisisCesta item = new AnalisisCesta(
                ent.getIdAnalisis(), ana.getDescripcion(), ana.getTipo(), ent.getIndicacion());
        AnalisisCesta[] res = rt.postForObject("http://MicroCestaAnalisis/cesta-analisis/agregar", item, AnalisisCesta[].class);
        return res != null ? Arrays.asList(res) : List.of();
    }

    public List<AnalisisCesta> verCestaAnalisis() {
        try {
            AnalisisCesta[] res = rt.getForObject("http://MicroCestaAnalisis/cesta-analisis/listar", AnalisisCesta[].class);
            return res != null ? Arrays.asList(res) : List.of();
        } catch (RestClientException ex) {
            return List.of();
        }
    }

    public List<AnalisisCesta> quitarAnalisis(Long idAnalisis) {
        rt.delete("http://MicroCestaAnalisis/cesta-analisis/quitar/" + idAnalisis);
        return verCestaAnalisis();
    }

    public Salida grabarAtencion(Entrada ent) {
        if (ent == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La solicitud no puede estar vacía");
        }
        CitaMedica cita = (ent.getIdCita() != null && ent.getIdCita() > 0) ? buscarCita(ent.getIdCita()) : null;
        if (cita == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cita médica no existe o es inválida");
        }
        if ("ATENDIDA".equalsIgnoreCase(cita.getEstado())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cita médica ya fue atendida");
        }
        if (ent.getIdMedico() == null || ent.getIdMedico() <= 0 || buscarMedico(ent.getIdMedico()) == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El médico no existe o es inválido");
        }

        // Verificar en MicroHistoria que la historia clínica de la cita exista
        Long idHistoriaReal = cita.getIdHistoria();
        if (idHistoriaReal == null || idHistoriaReal <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La cita no tiene una historia clínica asociada"
            );
        }
        try {
            Map<?, ?> hist = rt.getForObject("http://MicroHistoria/historia/buscar/" + idHistoriaReal, Map.class);
            if (hist == null || hist.get("idHistoria") == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La historia clínica de la cita no existe");
            }
        } catch (ResponseStatusException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se pudo validar la historia clínica en MicroHistoria");
        }
        if (ent.getIdHistoria() != null && !ent.getIdHistoria().equals(idHistoriaReal)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El idHistoria enviado no corresponde al paciente de la cita"
            );
        }

        if (ent.getDiagnostico() == null || ent.getDiagnostico().isBlank()
                || ent.getTratamiento() == null || ent.getTratamiento().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Diagnóstico y tratamiento son obligatorios");
        }

        Map<String, Object> payload = new HashMap<>();
        payload.put("idCita", ent.getIdCita());
        payload.put("idHistoria", idHistoriaReal);
        payload.put("idMedico", ent.getIdMedico());
        payload.put("fecha", LocalDate.now().toString());
        payload.put("hora", LocalTime.now().withNano(0).toString());
        payload.put("diagnostico", ent.getDiagnostico().trim());
        payload.put("tratamiento", ent.getTratamiento().trim());
        payload.put("listaMedicamentos", verCestaReceta());
        payload.put("listaAnalisis", verCestaAnalisis());

        Map<?, ?> atencionGuardada = rt.postForObject("http://MicroAtencion/atencion/grabar", payload, Map.class);
        if (atencionGuardada == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al persistir la atención médica");
        }

        // Actualizar el estado de la cita en MicroCita a ATENDIDA
        try {
            rt.put("http://MicroCita/citas/" + ent.getIdCita() + "/estado/ATENDIDA", null);
        } catch (Exception ignored) {}

        limpiarCestas();
        return armarSalida(atencionGuardada);
    }

    public Salida verSalida(Long idAtencion) {
        Map<?, ?> raw = rt.getForObject("http://MicroAtencion/atencion/buscar/" + idAtencion, Map.class);
        return raw != null ? armarSalida(raw) : null;
    }

    public List<Salida> buscarPorHistoria(Long idHistoria) {
        Map<?, ?>[] array = rt.getForObject("http://MicroAtencion/atencion/historia/" + idHistoria, Map[].class);
        return armarListaSalida(array);
    }

    public List<Salida> listarTodas() {
        Map<?, ?>[] array = rt.getForObject("http://MicroAtencion/atencion/listar", Map[].class);
        return armarListaSalida(array);
    }

    private void limpiarCestas() {
        try { rt.delete("http://MicroCestaReceta/cesta-receta/limpiar"); } catch (Exception ignored) {}
        try { rt.delete("http://MicroCestaAnalisis/cesta-analisis/limpiar"); } catch (Exception ignored) {}
    }

    private CitaMedica buscarCita(Long idCita) {
        try { return rt.getForObject("http://MicroCita/citas/" + idCita, CitaMedica.class); }
        catch (RestClientException ex) { return null; }
    }

    private Long buscarIdHistoriaPorPaciente(Long idPaciente) {
        if (idPaciente == null) return null;
        try {
            Map<?, ?> historia = rt.getForObject("http://MicroHistoria/historia/paciente/" + idPaciente, Map.class);
            return historia != null ? toLong(historia.get("idHistoria")) : null;
        } catch (RestClientException ex) {
            return null;
        }
    }

    private Medico buscarMedico(Long idMedico) {
        try { return rt.getForObject("http://MicroMedico/medicos/" + idMedico, Medico.class); }
        catch (RestClientException ex) { return null; }
    }

    private Medicamento buscarMedicamento(Long idMedicamento) {
        try { return rt.getForObject("http://MicroMedicamento/medicamentos/" + idMedicamento, Medicamento.class); }
        catch (RestClientException ex) { return null; }
    }

    private AnalisisClinico buscarAnalisis(Long idAnalisis) {
        try { return rt.getForObject("http://MicroAnalisis/analisis/" + idAnalisis, AnalisisClinico.class); }
        catch (RestClientException ex) { return null; }
    }

    private MedicamentoCesta crearMedicamentoCesta(Long idMed, String dosis, Integer cantidad) {
        Medicamento cat = idMed != null ? buscarMedicamento(idMed) : null;
        return new MedicamentoCesta(
                idMed,
                cat != null ? cat.getNombre() : "Medicamento #" + idMed,
                cat != null ? cat.getPresentacion() : null,
                dosis,
                cantidad);
    }

    private AnalisisCesta crearAnalisisCesta(Long idAna, String indicacion) {
        AnalisisClinico cat = idAna != null ? buscarAnalisis(idAna) : null;
        return new AnalisisCesta(
                idAna,
                cat != null ? cat.getDescripcion() : "Análisis #" + idAna,
                cat != null ? cat.getTipo() : null,
                indicacion);
    }

    private List<Salida> armarListaSalida(Map<?, ?>[] array) {
        if (array == null) return List.of();
        List<Salida> resultado = new ArrayList<>();
        for (Map<?, ?> item : array) {
            Salida s = armarSalida(item);
            if (s != null) resultado.add(s);
        }
        return resultado;
    }

    private Salida armarSalida(Map<?, ?> raw) {
        if (raw == null) return null;
        Map<?, ?> atencion = (Map<?, ?>) raw.get("atencion");
        if (atencion == null) return null;

        Long idCita = toLong(atencion.get("idCita"));
        Cita citaResumen = buscarCitaResumen(idCita);

        Long idMedico = toLong(atencion.get("idMedico"));
        Medico medico = idMedico != null ? buscarMedico(idMedico) : null;

        List<MedicamentoCesta> recetaMedica = new ArrayList<>();
        List<?> recetaItems = (List<?>) raw.get("receta");
        if (recetaItems != null) {
            for (Object obj : recetaItems) {
                if (obj instanceof Map<?, ?> item) {
                    recetaMedica.add(crearMedicamentoCesta(
                            toLong(item.get("idMedicamento")),
                            toStr(item.get("dosis")),
                            toInteger(item.get("cantidad"))));
                }
            }
        }

        List<AnalisisCesta> analisisClinicos = new ArrayList<>();
        List<?> analisisItems = (List<?>) raw.get("analisis");
        if (analisisItems != null) {
            for (Object obj : analisisItems) {
                if (obj instanceof Map<?, ?> item) {
                    analisisClinicos.add(crearAnalisisCesta(
                            toLong(item.get("idAnalisis")),
                            toStr(item.get("indicacion"))));
                }
            }
        }

        return new Salida(
                toLong(atencion.get("idAtencion")),
                toLong(atencion.get("idHistoria")),
                toLocalDate(atencion.get("fecha")),
                toLocalTime(atencion.get("hora")),
                toStr(atencion.get("diagnostico")),
                toStr(atencion.get("tratamiento")),
                citaResumen,
                medico,
                recetaMedica,
                analisisClinicos);
    }

    private Cita buscarCitaResumen(Long idCita) {
        if (idCita == null) return null;
        try {
            Map<?, ?> c = rt.getForObject("http://MicroCompCita/cita-compuesto/buscar/" + idCita, Map.class);
            if (c == null) return null;
            Map<?, ?> prog = c.get("programacion") instanceof Map<?, ?> m ? m : null;
            Map<?, ?> fr = c.get("franja") instanceof Map<?, ?> m ? m : null;
            return new Cita(
                    idCita,
                    prog != null ? toStr(prog.get("fecha")) : null,
                    prog != null ? toStr(prog.get("consultorio")) : null,
                    fr != null ? toStr(fr.get("horaInicio")) : null,
                    fr != null ? toStr(fr.get("horaFin")) : null,
                    toStr(c.get("estado"))
            );
        } catch (Exception ignored) {
            return new Cita(idCita, null, null, null, null, null);
        }
    }

    private Long toLong(Object val) { return val instanceof Number n ? n.longValue() : null; }
    private Integer toInteger(Object val) { return val instanceof Number n ? n.intValue() : null; }
    private String toStr(Object val) { return val != null ? val.toString() : null; }
    private LocalDate toLocalDate(Object val) { return val != null ? LocalDate.parse(val.toString()) : null; }
    private LocalTime toLocalTime(Object val) { return val != null ? LocalTime.parse(val.toString()) : null; }
}
