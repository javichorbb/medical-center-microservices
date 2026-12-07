package centromedico.MicroCompHistoria;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rt;

    public Salida grabarHistoria(Entrada ent) {
        if (ent == null || ent.getIdEnfermera() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idEnfermera es obligatorio");
        }

        Enfermera enfermera = null;
        try {
            enfermera = rt.getForObject("http://MicroEnfermera/enfermeras/" + ent.getIdEnfermera(), Enfermera.class);
        } catch (Exception ignored) {}
        if (enfermera == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La enfermera no existe: " + ent.getIdEnfermera());
        }

        // Resolver paciente: por idPaciente o registrando/buscando por DNI si es primera cita
        Paciente paciente = null;
        if (ent.getIdPaciente() != null) {
            try {
                paciente = rt.getForObject("http://MicroPaciente/pacientes/" + ent.getIdPaciente(), Paciente.class);
            } catch (Exception ignored) {}
            if (paciente == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El paciente no existe: " + ent.getIdPaciente());
            }
        } else if (ent.getDni() != null && !ent.getDni().isBlank()) {
            try {
                paciente = rt.getForObject("http://MicroPaciente/pacientes/dni/" + ent.getDni().trim(), Paciente.class);
            } catch (Exception ignored) {}

            if (paciente == null) {
                if (ent.getNombre() == null || ent.getNombre().isBlank()) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio para registrar un paciente nuevo");
                }
                Paciente nuevoPaciente = new Paciente(
                        null,
                        ent.getNombre().trim(),
                        ent.getDni().trim(),
                        ent.getGenero(),
                        ent.getTelefono(),
                        ent.getFechaNacimiento()
                );
                paciente = rt.postForObject("http://MicroPaciente/pacientes/grabar", nuevoPaciente, Paciente.class);
            }
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe enviar idPaciente o los datos del paciente (dni, nombre)");
        }

        if (paciente == null || paciente.getIdPaciente() == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo obtener o registrar al paciente");
        }

        try {
            Historia existente = rt.getForObject("http://MicroHistoria/historia/paciente/" + paciente.getIdPaciente(), Historia.class);
            if (existente != null && existente.getIdHistoria() != null) {
                return armarSalida(existente, enfermera, paciente);
            }
        } catch (Exception ignored) {}

        Historia nueva = new Historia(null, ent.getIdEnfermera(), paciente.getIdPaciente(), LocalDate.now());
        Historia guardada = rt.postForObject("http://MicroHistoria/historia/grabar", nueva, Historia.class);
        if (guardada == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al aperturar la historia clínica");
        }

        return armarSalida(guardada, enfermera, paciente);
    }

    public Salida verSalida(Long idHistoria) {
        if (idHistoria == null || idHistoria <= 0) {
            return null;
        }
        Historia historia = null;
        try {
            historia = rt.getForObject("http://MicroHistoria/historia/buscar/" + idHistoria, Historia.class);
        } catch (Exception ignored) {}
        return historia != null ? armarSalida(historia, null, null) : null;
    }

    public Salida buscarPorPaciente(Long idPaciente) {
        if (idPaciente == null || idPaciente <= 0) {
            return null;
        }
        Historia historia = null;
        try {
            historia = rt.getForObject("http://MicroHistoria/historia/paciente/" + idPaciente, Historia.class);
        } catch (Exception ignored) {}
        return historia != null ? armarSalida(historia, null, null) : null;
    }

    public List<Salida> listarTodas() {
        List<Salida> resultado = new ArrayList<>();
        try {
            Historia[] historias = rt.getForObject("http://MicroHistoria/historia/listar", Historia[].class);
            if (historias != null) {
                for (Historia h : historias) {
                    Salida s = armarSalida(h, null, null);
                    if (s != null) {
                        resultado.add(s);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar historias: " + e.getMessage());
        }
        return resultado;
    }

    private Salida armarSalida(Historia h, Enfermera enfPre, Paciente pacPre) {
        Enfermera enfermera = enfPre;
        if (enfermera == null && h.getIdEnfermera() != null) {
            try {
                enfermera = rt.getForObject("http://MicroEnfermera/enfermeras/" + h.getIdEnfermera(), Enfermera.class);
            } catch (Exception ignored) {}
        }

        Paciente paciente = pacPre;
        if (paciente == null && h.getIdPaciente() != null) {
            try {
                paciente = rt.getForObject("http://MicroPaciente/pacientes/" + h.getIdPaciente(), Paciente.class);
            } catch (Exception ignored) {}
        }

        List<AtencionMedica> atenciones = obtenerAtencionesReales(h.getIdHistoria());
        return new Salida(h.getIdHistoria(), h.getFechaApertura(), enfermera, paciente, atenciones);
    }

    private List<AtencionMedica> obtenerAtencionesReales(Long idHistoria) {
        if (idHistoria == null) {
            return List.of();
        }
        try {
            Map<?, ?>[] rawList = rt.getForObject("http://MicroAtencion/atencion/historia/" + idHistoria, Map[].class);
            if (rawList == null) {
                return List.of();
            }
            List<AtencionMedica> resultado = new ArrayList<>();
            for (Map<?, ?> raw : rawList) {
                Map<?, ?> at = (Map<?, ?>) raw.get("atencion");
                if (at == null) continue;

                Long idMed = toLong(at.get("idMedico"));
                Medico medico = null;
                if (idMed != null) {
                    try { medico = rt.getForObject("http://MicroMedico/medicos/" + idMed, Medico.class); }
                    catch (Exception ignored) {}
                }

                List<MedicamentoCesta> receta = new ArrayList<>();
                List<?> rawReceta = (List<?>) raw.get("receta");
                if (rawReceta != null) {
                    for (Object obj : rawReceta) {
                        if (obj instanceof Map<?, ?> item) {
                            Long idMedItem = toLong(item.get("idMedicamento"));
                            Map<?, ?> cat = null;
                            try { cat = rt.getForObject("http://MicroMedicamento/medicamentos/" + idMedItem, Map.class); }
                            catch (Exception ignored) {}
                            receta.add(new MedicamentoCesta(
                                    idMedItem,
                                    cat != null ? toStr(cat.get("nombre")) : "Medicamento #" + idMedItem,
                                    cat != null ? toStr(cat.get("presentacion")) : null,
                                    toStr(item.get("dosis")),
                                    toInteger(item.get("cantidad"))));
                        }
                    }
                }

                List<AnalisisCesta> analisis = new ArrayList<>();
                List<?> rawAna = (List<?>) raw.get("analisis");
                if (rawAna != null) {
                    for (Object obj : rawAna) {
                        if (obj instanceof Map<?, ?> item) {
                            Long idAna = toLong(item.get("idAnalisis"));
                            Map<?, ?> cat = null;
                            try { cat = rt.getForObject("http://MicroAnalisis/analisis/" + idAna, Map.class); }
                            catch (Exception ignored) {}
                            analisis.add(new AnalisisCesta(
                                    idAna,
                                    cat != null ? toStr(cat.get("descripcion")) : "Análisis #" + idAna,
                                    cat != null ? toStr(cat.get("tipo")) : null,
                                    toStr(item.get("indicacion"))));
                        }
                    }
                }

                resultado.add(new AtencionMedica(
                        toLong(at.get("idAtencion")),
                        toLong(at.get("idHistoria")),
                        toLocalDate(at.get("fecha")),
                        toLocalTime(at.get("hora")),
                        toStr(at.get("diagnostico")),
                        toStr(at.get("tratamiento")),
                        buscarCitaResumen(toLong(at.get("idCita"))),
                        medico,
                        receta,
                        analisis));
            }
            return resultado;
        } catch (Exception e) {
            return List.of();
        }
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

    public Object validarEnfermera(Map<String, Object> ent) {
        return rt.postForObject("http://MicroEnfermera/enfermeras/validar", ent, Object.class);
    }

    public Salida buscarPorDni(String dni) {
        Paciente p = null;
        try {
            p = rt.getForObject("http://MicroPaciente/pacientes/dni/" + dni, Paciente.class);
        } catch (Exception ignored) {}
        if (p == null || p.getIdPaciente() == null) {
            return null;
        }
        return buscarPorPaciente(p.getIdPaciente());
    }

    private Long toLong(Object val) { return val instanceof Number n ? n.longValue() : null; }
    private Integer toInteger(Object val) { return val instanceof Number n ? n.intValue() : null; }
    private String toStr(Object val) { return val != null ? val.toString() : null; }
    private LocalDate toLocalDate(Object val) { return val != null ? LocalDate.parse(val.toString()) : null; }
    private LocalTime toLocalTime(Object val) { return val != null ? LocalTime.parse(val.toString()) : null; }
}
