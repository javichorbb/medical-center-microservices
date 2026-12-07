package centromedico.MicroCompProgramacionHorario;

import java.time.LocalTime;

public class FranjaHoraria {

    private Long idFranja;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String estado;

    public FranjaHoraria() {
    }

    public FranjaHoraria(Long idFranja, LocalTime horaInicio, LocalTime horaFin, String estado) {
        this.idFranja = idFranja;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = estado;
    }

    public Long getIdFranja() { return idFranja; }
    public void setIdFranja(Long idFranja) { this.idFranja = idFranja; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
