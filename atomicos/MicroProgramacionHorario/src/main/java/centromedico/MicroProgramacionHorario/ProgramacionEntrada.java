package centromedico.MicroProgramacionHorario;

import java.time.LocalDate;
import java.util.List;

public class ProgramacionEntrada {

    private Long idPersonal;
    private Long idMedico;
    private LocalDate fecha;
    private String consultorio;
    private String estado;
    private List<DetalleProgramacion> detalles;

    public Long getIdPersonal() { return idPersonal; }
    public void setIdPersonal(Long idPersonal) { this.idPersonal = idPersonal; }
    public Long getIdMedico() { return idMedico; }
    public void setIdMedico(Long idMedico) { this.idMedico = idMedico; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getConsultorio() { return consultorio; }
    public void setConsultorio(String consultorio) { this.consultorio = consultorio; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public List<DetalleProgramacion> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleProgramacion> detalles) { this.detalles = detalles; }
}
