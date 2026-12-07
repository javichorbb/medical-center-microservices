package centromedico.MicroCompCita;

public class Salida {

    private Long idCita;
    private Long idHistoria;
    private String estado;
    private Paciente paciente;
    private Medico medico;
    private ProgramacionHorario programacion;
    private FranjaHoraria franja;

    public Salida() {
    }

    public Salida(Long idCita, Long idHistoria, String estado, Paciente paciente, Medico medico,
                  ProgramacionHorario programacion, FranjaHoraria franja) {
        this.idCita = idCita;
        this.idHistoria = idHistoria;
        this.estado = estado;
        this.paciente = paciente;
        this.medico = medico;
        this.programacion = programacion;
        this.franja = franja;
    }

    public Long getIdCita() { return idCita; }
    public void setIdCita(Long idCita) { this.idCita = idCita; }
    public Long getIdHistoria() { return idHistoria; }
    public void setIdHistoria(Long idHistoria) { this.idHistoria = idHistoria; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }
    public ProgramacionHorario getProgramacion() { return programacion; }
    public void setProgramacion(ProgramacionHorario programacion) { this.programacion = programacion; }
    public FranjaHoraria getFranja() { return franja; }
    public void setFranja(FranjaHoraria franja) { this.franja = franja; }
}
