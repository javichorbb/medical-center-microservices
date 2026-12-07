package centromedico.MicroCompProgramacionHorario;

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

    public List<?> agregarFranjaCesta(Entrada ent) {
        if (ent == null || ent.getIdFranja() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idFranja es obligatorio");
        }
        FranjaHoraria franja = null;
        try {
            franja = rt.getForObject("http://MicroFranjaHoraria/franjas/" + ent.getIdFranja(), FranjaHoraria.class);
        } catch (Exception ignored) {}
        if (franja == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La franja no existe en catálogo: " + ent.getIdFranja());
        }
        Map<String, Object> item = new HashMap<>();
        item.put("idFranja", franja.getIdFranja());
        item.put("horaInicio", franja.getHoraInicio());
        item.put("horaFin", franja.getHoraFin());
        return rt.postForObject("http://MicroCestaFranja/cesta-franja/agregar", item, List.class);
    }

    public List<?> verCestaFranja() {
        List<?> cesta = rt.getForObject("http://MicroCestaFranja/cesta-franja/listar", List.class);
        return cesta != null ? cesta : List.of();
    }

    public List<?> quitarFranjaCesta(Long idFranja) {
        rt.delete("http://MicroCestaFranja/cesta-franja/quitar/" + idFranja);
        return verCestaFranja();
    }

    public Salida grabarProgramacion(Entrada ent) {
        if (ent == null || ent.getIdPersonal() == null || ent.getIdMedico() == null
                || ent.getFecha() == null || ent.getConsultorio() == null || ent.getConsultorio().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Complete todos los campos de la programación");
        }

        Personal personal = null;
        try {
            personal = rt.getForObject("http://MicroPersonal/personal/" + ent.getIdPersonal(), Personal.class);
        } catch (Exception ignored) {}
        if (personal == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Personal no encontrado: " + ent.getIdPersonal());
        }

        Medico medico = null;
        try {
            medico = rt.getForObject("http://MicroMedico/medicos/" + ent.getIdMedico(), Medico.class);
        } catch (Exception ignored) {}
        if (medico == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Médico no encontrado: " + ent.getIdMedico());
        }

        FranjaHoraria[] cesta = rt.getForObject("http://MicroCestaFranja/cesta-franja/listar", FranjaHoraria[].class);
        if (cesta == null || cesta.length == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe agregar al menos una franja horaria en la cesta");
        }

        List<Map<String, Object>> detalles = new ArrayList<>();
        for (FranjaHoraria f : cesta) {
            Map<String, Object> d = new HashMap<>();
            d.put("idFranja", f.getIdFranja());
            d.put("estado", "DISPONIBLE");
            detalles.add(d);
        }

        Map<String, Object> payload = new HashMap<>();
        payload.put("idPersonal", ent.getIdPersonal());
        payload.put("idMedico", ent.getIdMedico());
        payload.put("fecha", ent.getFecha());
        payload.put("consultorio", ent.getConsultorio().trim());
        payload.put("estado", "ACTIVO");
        payload.put("detalles", detalles);

        ProgramacionHorario progGuardada = rt.postForObject(
                "http://MicroProgramacionHorario/programaciones/grabar",
                payload,
                ProgramacionHorario.class
        );
        if (progGuardada == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo grabar la programación");
        }

        rt.delete("http://MicroCestaFranja/cesta-franja/limpiar");
        return armarSalida(progGuardada, personal, medico);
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
        } catch (Exception ignored) {}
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
        } catch (Exception ignored) {}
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
        } catch (Exception ignored) {}
        return resultado;
    }

    public Object validarPersonal(Map<String, Object> ent) {
        return rt.postForObject("http://MicroPersonal/personal/validar", ent, Object.class);
    }

    public List<?> listarMedicos() {
        List<?> res = rt.getForObject("http://MicroMedico/medicos/listar", List.class);
        return res != null ? res : List.of();
    }

    public List<?> listarCatalogoFranjas() {
        List<?> res = rt.getForObject("http://MicroFranjaHoraria/franjas/listar", List.class);
        return res != null ? res : List.of();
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

        List<FranjaHoraria> franjas = new ArrayList<>();
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object>[] detalles = rt.getForObject(
                    "http://MicroProgramacionHorario/programaciones/" + prog.getIdProgramacion() + "/detalles",
                    Map[].class
            );
            if (detalles != null) {
                for (Map<String, Object> det : detalles) {
                    Long idFranja = Long.valueOf(det.get("idFranja").toString());
                    String estado = det.get("estado") != null ? det.get("estado").toString() : "DISPONIBLE";
                    FranjaHoraria cat = null;
                    try {
                        cat = rt.getForObject("http://MicroFranjaHoraria/franjas/" + idFranja, FranjaHoraria.class);
                    } catch (Exception ignored) {}
                    if (cat != null) {
                        franjas.add(new FranjaHoraria(cat.getIdFranja(), cat.getHoraInicio(), cat.getHoraFin(), estado));
                    }
                }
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
