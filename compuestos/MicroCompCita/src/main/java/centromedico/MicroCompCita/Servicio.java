package centromedico.MicroCompCita;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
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

    @SuppressWarnings("unchecked")
    public Salida grabarCita(Entrada ent) {
        if (ent == null || ent.getIdProgramacion() == null || ent.getIdFranja() == null || ent.getIdHistoria() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idProgramacion, idFranja e idHistoria son obligatorios");
        }

        // 1. Validar que el turno (idProgramacion, idFranja) exista en DetalleProgramacion y esté DISPONIBLE
        Map<String, Object> detalle = null;
        try {
            detalle = rt.getForObject(
                    "http://MicroProgramacionHorario/programaciones/" + ent.getIdProgramacion() + "/detalle/" + ent.getIdFranja(),
                    Map.class
            );
        } catch (Exception ignored) {}
        if (detalle == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La franja no está asignada a la programación indicada");
        }
        String estadoDet = detalle.get("estado") != null ? detalle.get("estado").toString() : "";
        if (!"DISPONIBLE".equalsIgnoreCase(estadoDet)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La franja horaria ya no está disponible");
        }

        FranjaHoraria franja = null;
        try {
            franja = rt.getForObject("http://MicroFranjaHoraria/franjas/" + ent.getIdFranja(), FranjaHoraria.class);
        } catch (Exception ignored) {}
        if (franja == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La franja horaria no existe en catálogo: " + ent.getIdFranja());
        }

        // 2. Validar que la Historia Clínica exista en MicroHistoria y obtener al Paciente
        Map<String, Object> historia = null;
        try {
            historia = rt.getForObject("http://MicroHistoria/historia/buscar/" + ent.getIdHistoria(), Map.class);
        } catch (Exception ignored) {}
        if (historia == null || historia.get("idPaciente") == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La historia clínica no existe: " + ent.getIdHistoria());
        }

        Long idPaciente = Long.valueOf(historia.get("idPaciente").toString());
        Paciente paciente = null;
        try {
            paciente = rt.getForObject("http://MicroPaciente/pacientes/" + idPaciente, Paciente.class);
        } catch (Exception ignored) {}
        if (paciente == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El paciente de la historia no existe: " + idPaciente);
        }

        // 3. Obtener ProgramacionHorario y Medico
        ProgramacionHorario prog = null;
        try {
            prog = rt.getForObject("http://MicroProgramacionHorario/programaciones/" + ent.getIdProgramacion(), ProgramacionHorario.class);
        } catch (Exception ignored) {}

        Medico medico = null;
        if (prog != null && prog.getIdMedico() != null) {
            try {
                medico = rt.getForObject("http://MicroMedico/medicos/" + prog.getIdMedico(), Medico.class);
            } catch (Exception ignored) {}
        }

        // 4. Grabar CitaMedica en MicroCita (estado RESERVADA)
        CitaMedica nuevaCita = new CitaMedica(null, ent.getIdProgramacion(), ent.getIdFranja(), ent.getIdHistoria(), "RESERVADA");
        CitaMedica citaGuardada = rt.postForObject("http://MicroCita/citas/grabar", nuevaCita, CitaMedica.class);
        if (citaGuardada == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo registrar la cita");
        }

        // 5. Actualizar el estado del detalle (idProgramacion, idFranja) a RESERVADO
        try {
            rt.put("http://MicroProgramacionHorario/programaciones/" + ent.getIdProgramacion()
                    + "/franja/" + ent.getIdFranja() + "/estado/RESERVADO", null);
            franja.setEstado("RESERVADO");
        } catch (Exception e) {
            System.err.println("Error al actualizar estado de franja: " + e.getMessage());
        }

        return new Salida(citaGuardada.getIdCita(), citaGuardada.getIdHistoria(), citaGuardada.getEstado(), paciente, medico, prog, franja);
    }

    public Salida verSalida(Long idCita) {
        if (idCita == null || idCita <= 0) {
            return null;
        }
        CitaMedica cita = null;
        try {
            cita = rt.getForObject("http://MicroCita/citas/" + idCita, CitaMedica.class);
        } catch (Exception ignored) {}
        return cita != null ? armarSalida(cita) : null;
    }

    public List<Salida> listarTodas() {
        List<Salida> resultado = new ArrayList<>();
        try {
            CitaMedica[] citas = rt.getForObject("http://MicroCita/citas/listar", CitaMedica[].class);
            if (citas != null) {
                for (CitaMedica c : citas) {
                    Salida s = armarSalida(c);
                    if (s != null) {
                        resultado.add(s);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar citas: " + e.getMessage());
        }
        return resultado;
    }

    public List<String> listarEspecialidades() {
        try {
            String[] esp = rt.getForObject("http://MicroMedico/medicos/especialidades", String[].class);
            return esp != null ? Arrays.asList(esp) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    public List<Medico> listarMedicosPorEspecialidad(String especialidad) {
        try {
            Medico[] medicos = rt.getForObject("http://MicroMedico/medicos/especialidad/" + especialidad, Medico[].class);
            return medicos != null ? Arrays.asList(medicos) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> buscarPacientePorDni(String dni) {
        try {
            Paciente p = rt.getForObject("http://MicroPaciente/pacientes/dni/" + dni, Paciente.class);
            if (p == null || p.getIdPaciente() == null) {
                return null;
            }
            Map<String, Object> hist = rt.getForObject("http://MicroHistoria/historia/paciente/" + p.getIdPaciente(), Map.class);
            if (hist == null || hist.get("idHistoria") == null) {
                return null;
            }
            Map<String, Object> res = new HashMap<>();
            res.put("idHistoria", Long.valueOf(hist.get("idHistoria").toString()));
            res.put("idPaciente", p.getIdPaciente());
            res.put("nombre", p.getNombre());
            res.put("dni", p.getDni());
            return res;
        } catch (Exception e) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private Salida armarSalida(CitaMedica cita) {
        Paciente paciente = null;
        if (cita.getIdHistoria() != null) {
            try {
                Map<String, Object> hist = rt.getForObject("http://MicroHistoria/historia/buscar/" + cita.getIdHistoria(), Map.class);
                if (hist != null && hist.get("idPaciente") != null) {
                    Long idPac = Long.valueOf(hist.get("idPaciente").toString());
                    paciente = rt.getForObject("http://MicroPaciente/pacientes/" + idPac, Paciente.class);
                }
            } catch (Exception ignored) {}
        }

        FranjaHoraria franja = null;
        if (cita.getIdFranja() != null) {
            try {
                franja = rt.getForObject("http://MicroFranjaHoraria/franjas/" + cita.getIdFranja(), FranjaHoraria.class);
            } catch (Exception ignored) {}
        }

        ProgramacionHorario prog = null;
        if (cita.getIdProgramacion() != null) {
            try {
                prog = rt.getForObject("http://MicroProgramacionHorario/programaciones/" + cita.getIdProgramacion(), ProgramacionHorario.class);
            } catch (Exception ignored) {}
        }

        if (franja != null && cita.getIdProgramacion() != null) {
            try {
                Map<String, Object> det = rt.getForObject(
                        "http://MicroProgramacionHorario/programaciones/" + cita.getIdProgramacion() + "/detalle/" + cita.getIdFranja(),
                        Map.class
                );
                if (det != null && det.get("estado") != null) {
                    franja.setEstado(det.get("estado").toString());
                }
            } catch (Exception ignored) {}
        }

        Medico medico = null;
        if (prog != null && prog.getIdMedico() != null) {
            try {
                medico = rt.getForObject("http://MicroMedico/medicos/" + prog.getIdMedico(), Medico.class);
            } catch (Exception ignored) {}
        }

        return new Salida(cita.getIdCita(), cita.getIdHistoria(), cita.getEstado(), paciente, medico, prog, franja);
    }
}
