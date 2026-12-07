package centromedico.MicroCestaFranja;

import java.time.LocalTime;

public class FranjaCesta {
    private Long idFranja;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public FranjaCesta() {
    }

    public FranjaCesta(Long idFranja, LocalTime horaInicio, LocalTime horaFin) {
        this.idFranja = idFranja;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public Long getIdFranja() { return idFranja; }
    public void setIdFranja(Long idFranja) { this.idFranja = idFranja; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
}
