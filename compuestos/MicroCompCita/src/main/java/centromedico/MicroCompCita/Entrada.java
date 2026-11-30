package centromedico.MicroCompCita;

public class Entrada {

    private Long idFranja;
    private Long idPaciente;

    public Entrada() {
    }

    public Entrada(Long idFranja, Long idPaciente) {
        this.idFranja = idFranja;
        this.idPaciente = idPaciente;
    }

    public Long getIdFranja() {
        return idFranja;
    }

    public void setIdFranja(Long idFranja) {
        this.idFranja = idFranja;
    }

    public Long getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(Long idPaciente) {
        this.idPaciente = idPaciente;
    }
}
