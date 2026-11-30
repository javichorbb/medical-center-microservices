package centromedico.MicroCompProgramacionHorario;

import java.time.LocalDate;
import java.util.List;

public class Salida {

    private Long idProgramacion;
    private LocalDate fecha;
    private String consultorio;
    private String estado;
    private Personal personal;
    private Medico medico;
    private List<FranjaHoraria> franjasHorarias;

    public Salida() {
    }

    public Salida(Long idProgramacion, LocalDate fecha, String consultorio, String estado,
                  Personal personal, Medico medico, List<FranjaHoraria> franjasHorarias) {
        this.idProgramacion = idProgramacion;
        this.fecha = fecha;
        this.consultorio = consultorio;
        this.estado = estado;
        this.personal = personal;
        this.medico = medico;
        this.franjasHorarias = franjasHorarias;
    }

    public Long getIdProgramacion() {
        return idProgramacion;
    }

    public void setIdProgramacion(Long idProgramacion) {
        this.idProgramacion = idProgramacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public List<FranjaHoraria> getFranjasHorarias() {
        return franjasHorarias;
    }

    public void setFranjasHorarias(List<FranjaHoraria> franjasHorarias) {
        this.franjasHorarias = franjasHorarias;
    }
}
