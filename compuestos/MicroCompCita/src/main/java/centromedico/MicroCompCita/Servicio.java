package centromedico.MicroCompCita;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rt;

    public Salida grabarCita(Entrada ent) {
        if (ent == null || ent.getIdFranja() == null || ent.getIdPaciente() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idFranja e idPaciente son obligatorios");
        }

        // 1. Validar que la FranjaHoraria exista y esté DISPONIBLE
        FranjaHoraria franja = null;
        try {
            franja = rt.getForObject("http://MicroFranjaHoraria/franjas/" + ent.getIdFranja(), FranjaHoraria.class);
        } catch (Exception ignored) {}
        if (franja == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La franja horaria no existe: " + ent.getIdFranja());
        }
        if (!"DISPONIBLE".equalsIgnoreCase(franja.getEstado())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La franja horaria ya no está disponible");
        }

        // 2. Validar que el Paciente exista en MicroPaciente
        Paciente paciente = null;
        try {
            paciente = rt.getForObject("http://MicroPaciente/pacientes/" + ent.getIdPaciente(), Paciente.class);
        } catch (Exception ignored) {}
        if (paciente == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El paciente no existe: " + ent.getIdPaciente());
        }

        // 3. Obtener ProgramacionHorario y Medico
        ProgramacionHorario prog = null;
        if (franja.getIdProgramacion() != null) {
            try {
                prog = rt.getForObject("http://MicroProgramacionHorario/programaciones/" + franja.getIdProgramacion(), ProgramacionHorario.class);
            } catch (Exception ignored) {}
        }

        Medico medico = null;
        if (prog != null && prog.getIdMedico() != null) {
            try {
                medico = rt.getForObject("http://MicroMedico/medicos/" + prog.getIdMedico(), Medico.class);
            } catch (Exception ignored) {}
        }

        // 4. Grabar CitaMedica en MicroCita (estado RESERVADA)
        CitaMedica nuevaCita = new CitaMedica(null, ent.getIdFranja(), ent.getIdPaciente(), "RESERVADA");
        CitaMedica citaGuardada = rt.postForObject("http://MicroCita/citas/grabar", nuevaCita, CitaMedica.class);
        if (citaGuardada == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo registrar la cita");
        }

        // 5. Actualizar el estado de la FranjaHoraria a RESERVADO
        try {
            rt.put("http://MicroFranjaHoraria/franjas/" + ent.getIdFranja() + "/estado/RESERVADO", null);
            franja.setEstado("RESERVADO");
        } catch (Exception e) {
            System.err.println("Error al actualizar estado de franja: " + e.getMessage());
        }

        return new Salida(citaGuardada.getIdCita(), citaGuardada.getEstado(), paciente, medico, prog, franja);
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

    private Salida armarSalida(CitaMedica cita) {
        Paciente paciente = null;
        if (cita.getIdPaciente() != null) {
            try {
                paciente = rt.getForObject("http://MicroPaciente/pacientes/" + cita.getIdPaciente(), Paciente.class);
            } catch (Exception ignored) {}
        }

        FranjaHoraria franja = null;
        if (cita.getIdFranja() != null) {
            try {
                franja = rt.getForObject("http://MicroFranjaHoraria/franjas/" + cita.getIdFranja(), FranjaHoraria.class);
            } catch (Exception ignored) {}
        }

        ProgramacionHorario prog = null;
        if (franja != null && franja.getIdProgramacion() != null) {
            try {
                prog = rt.getForObject("http://MicroProgramacionHorario/programaciones/" + franja.getIdProgramacion(), ProgramacionHorario.class);
            } catch (Exception ignored) {}
        }

        Medico medico = null;
        if (prog != null && prog.getIdMedico() != null) {
            try {
                medico = rt.getForObject("http://MicroMedico/medicos/" + prog.getIdMedico(), Medico.class);
            } catch (Exception ignored) {}
        }

        return new Salida(cita.getIdCita(), cita.getEstado(), paciente, medico, prog, franja);
    }
}
