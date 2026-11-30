package centromedico.MicroCompProgramacionHorario;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Servicio {

    @Autowired
    private RestTemplate rt;

    public Salida grabarProgramacion(Entrada ent) {
        if (ent == null || ent.getIdPersonal() == null || ent.getIdMedico() == null
                || ent.getFecha() == null || ent.getConsultorio() == null || ent.getConsultorio().isBlank()) {
            return null;
        }

        Personal personal = null;
        try {
            personal = rt.getForObject("http://MicroPersonal/personal/" + ent.getIdPersonal(), Personal.class);
        } catch (Exception e) {
            System.err.println("Error al validar personal: " + e.getMessage());
        }
        if (personal == null) {
            return null;
        }

        Medico medico = null;
        try {
            medico = rt.getForObject("http://MicroMedico/medicos/" + ent.getIdMedico(), Medico.class);
        } catch (Exception e) {
            System.err.println("Error al validar medico: " + e.getMessage());
        }
        if (medico == null) {
            return null;
        }

        ProgramacionHorario nuevaProg = new ProgramacionHorario(
                null,
                ent.getIdPersonal(),
                ent.getIdMedico(),
                ent.getFecha(),
                ent.getConsultorio().trim(),
                "ACTIVO"
        );

        ProgramacionHorario progGuardada = null;
        try {
            progGuardada = rt.postForObject(
                    "http://MicroProgramacionHorario/programaciones/grabar",
                    nuevaProg,
                    ProgramacionHorario.class
            );
        } catch (Exception e) {
            System.err.println("Error al grabar programacion: " + e.getMessage());
            return null;
        }

        if (progGuardada == null) {
            return null;
        }

        return armarSalida(progGuardada, personal, medico);
    }

    public Salida agregarFranja(Entrada ent) {
        if (ent == null || ent.getIdProgramacion() == null
                || ent.getHoraInicio() == null || ent.getHoraFin() == null) {
            return null;
        }

        // Validar que exista el idProgramacion en MicroProgramacionHorario
        ProgramacionHorario prog = null;
        try {
            prog = rt.getForObject(
                    "http://MicroProgramacionHorario/programaciones/" + ent.getIdProgramacion(),
                    ProgramacionHorario.class
            );
        } catch (Exception e) {
            System.err.println("Error al validar programacion: " + e.getMessage());
        }
        if (prog == null) {
            return null;
        }

        // Registrar franja en MicroFranjaHoraria (valida máx 20 min y cero traslapes)
        FranjaHoraria nuevaFranja = new FranjaHoraria(
                null,
                ent.getIdProgramacion(),
                ent.getHoraInicio(),
                ent.getHoraFin(),
                "DISPONIBLE"
        );
        rt.postForObject("http://MicroFranjaHoraria/franjas/grabar", nuevaFranja, FranjaHoraria.class);

        return armarSalida(prog, null, null);
    }

    public Salida quitarFranja(Long idFranja) {
        if (idFranja == null || idFranja <= 0) {
            return null;
        }
        FranjaHoraria franja = null;
        try {
            franja = rt.getForObject("http://MicroFranjaHoraria/franjas/" + idFranja, FranjaHoraria.class);
        } catch (Exception ignored) {}
        if (franja == null) {
            return null;
        }
        rt.delete("http://MicroFranjaHoraria/franjas/" + idFranja);
        return verSalida(franja.getIdProgramacion());
    }

    public Salida verSalida(Long idProgramacion) {
        if (idProgramacion == null || idProgramacion <= 0) {
            return null;
        }

        ProgramacionHorario prog = null;
        try {
            prog = rt.getForObject(
                    "http://MicroProgramacionHorario/programaciones/" + idProgramacion,
                    ProgramacionHorario.class
            );
        } catch (Exception e) {
            System.err.println("Error al buscar programacion: " + e.getMessage());
            return null;
        }

        return prog != null ? armarSalida(prog, null, null) : null;
    }

    public List<Salida> listarPorEspecialidad(String especialidad) {
        List<Salida> resultado = new ArrayList<>();
        try {
            Medico[] medicos = rt.getForObject(
                    "http://MicroMedico/medicos/especialidad/" + especialidad,
                    Medico[].class
            );
            if (medicos != null) {
                for (Medico m : medicos) {
                    ProgramacionHorario[] progs = rt.getForObject(
                            "http://MicroProgramacionHorario/programaciones/medico/" + m.getIdMedico(),
                            ProgramacionHorario[].class
                    );
                    if (progs != null) {
                        for (ProgramacionHorario p : progs) {
                            Salida s = armarSalida(p, null, m);
                            if (s != null) {
                                resultado.add(s);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar por especialidad: " + e.getMessage());
        }
        return resultado;
    }

    public List<Salida> listarTodas() {
        List<Salida> resultado = new ArrayList<>();
        try {
            ProgramacionHorario[] progs = rt.getForObject(
                    "http://MicroProgramacionHorario/programaciones/listar",
                    ProgramacionHorario[].class
            );
            if (progs != null) {
                for (ProgramacionHorario p : progs) {
                    Salida s = armarSalida(p, null, null);
                    if (s != null) {
                        resultado.add(s);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al listar todas las programaciones: " + e.getMessage());
        }
        return resultado;
    }

    private Salida armarSalida(ProgramacionHorario prog, Personal personalPreCargado, Medico medicoPreCargado) {
        Personal personal = personalPreCargado;
        if (personal == null && prog.getIdPersonal() != null) {
            try {
                personal = rt.getForObject("http://MicroPersonal/personal/" + prog.getIdPersonal(), Personal.class);
            } catch (Exception ignored) {}
        }

        Medico medico = medicoPreCargado;
        if (medico == null && prog.getIdMedico() != null) {
            try {
                medico = rt.getForObject("http://MicroMedico/medicos/" + prog.getIdMedico(), Medico.class);
            } catch (Exception ignored) {}
        }

        List<FranjaHoraria> franjas = List.of();
        try {
            FranjaHoraria[] franjasArray = rt.getForObject(
                    "http://MicroFranjaHoraria/franjas/programacion/" + prog.getIdProgramacion(),
                    FranjaHoraria[].class
            );
            if (franjasArray != null) {
                franjas = Arrays.asList(franjasArray);
            }
        } catch (Exception ignored) {}

        return new Salida(
                prog.getIdProgramacion(),
                prog.getFecha(),
                prog.getConsultorio(),
                prog.getEstado(),
                personal,
                medico,
                franjas
        );
    }
}
