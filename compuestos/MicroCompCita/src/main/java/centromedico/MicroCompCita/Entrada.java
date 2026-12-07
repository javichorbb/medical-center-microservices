package centromedico.MicroCompCita;

public class Entrada {

    private Long idProgramacion;
    private Long idFranja;
    private Long idHistoria;

    public Entrada() {
    }

    public Entrada(Long idProgramacion, Long idFranja, Long idHistoria) {
        this.idProgramacion = idProgramacion;
        this.idFranja = idFranja;
        this.idHistoria = idHistoria;
    }

    public Long getIdProgramacion() { return idProgramacion; }
    public void setIdProgramacion(Long idProgramacion) { this.idProgramacion = idProgramacion; }
    public Long getIdFranja() { return idFranja; }
    public void setIdFranja(Long idFranja) { this.idFranja = idFranja; }
    public Long getIdHistoria() { return idHistoria; }
    public void setIdHistoria(Long idHistoria) { this.idHistoria = idHistoria; }
}
