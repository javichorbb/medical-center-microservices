package centromedico.MicroCompAtencion;

public class CitaMedica {
    private Long idCita;
    private Long idFranja;
    private Long idPaciente;
    private String estado;

    public Long getIdCita() { return idCita; }
    public void setIdCita(Long idCita) { this.idCita = idCita; }
    public Long getIdFranja() { return idFranja; }
    public void setIdFranja(Long idFranja) { this.idFranja = idFranja; }
    public Long getIdPaciente() { return idPaciente; }
    public void setIdPaciente(Long idPaciente) { this.idPaciente = idPaciente; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
