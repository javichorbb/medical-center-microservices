package centromedico.MicroCompAtencion;

public class CitaMedica {
    private Long idCita;
    private Long idProgramacion;
    private Long idFranja;
    private Long idHistoria;
    private String estado;

    public Long getIdCita() { return idCita; }
    public void setIdCita(Long idCita) { this.idCita = idCita; }
    public Long getIdProgramacion() { return idProgramacion; }
    public void setIdProgramacion(Long idProgramacion) { this.idProgramacion = idProgramacion; }
    public Long getIdFranja() { return idFranja; }
    public void setIdFranja(Long idFranja) { this.idFranja = idFranja; }
    public Long getIdHistoria() { return idHistoria; }
    public void setIdHistoria(Long idHistoria) { this.idHistoria = idHistoria; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
