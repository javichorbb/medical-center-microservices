package centromedico.MicroCompProgramacionHorario;

import java.time.LocalDate;

public class Entrada {

    private Long idPersonal;
    private Long idMedico;
    private LocalDate fecha;
    private String consultorio;
    private Long idFranja;

    public Entrada() {
    }

    public Long getIdPersonal() { return idPersonal; }
    public void setIdPersonal(Long idPersonal) { this.idPersonal = idPersonal; }
    public Long getIdMedico() { return idMedico; }
    public void setIdMedico(Long idMedico) { this.idMedico = idMedico; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getConsultorio() { return consultorio; }
    public void setConsultorio(String consultorio) { this.consultorio = consultorio; }
    public Long getIdFranja() { return idFranja; }
    public void setIdFranja(Long idFranja) { this.idFranja = idFranja; }
}
