package centromedico.MicroCompHistoria;

public class Cita {
    private Long idCita;
    private String fecha;
    private String consultorio;
    private String horaInicio;
    private String horaFin;
    private String estado;

    public Cita() {}

    public Cita(Long idCita, String fecha, String consultorio, String horaInicio, String horaFin, String estado) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.consultorio = consultorio;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = estado;
    }

    public Long getIdCita() { return idCita; }
    public void setIdCita(Long idCita) { this.idCita = idCita; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getConsultorio() { return consultorio; }
    public void setConsultorio(String consultorio) { this.consultorio = consultorio; }
    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public String getHoraFin() { return horaFin; }
    public void setHoraFin(String horaFin) { this.horaFin = horaFin; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
