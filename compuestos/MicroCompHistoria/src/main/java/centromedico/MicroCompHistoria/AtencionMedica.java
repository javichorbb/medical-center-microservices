package centromedico.MicroCompHistoria;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class AtencionMedica {
    private Long idAtencion;
    private Long idHistoria;
    private LocalDate fecha;
    private LocalTime hora;
    private String diagnostico;
    private String tratamiento;
    private Cita cita;
    private Medico medico;
    private List<MedicamentoCesta> recetaMedica;
    private List<AnalisisCesta> analisisClinicos;

    public AtencionMedica() {}

    public AtencionMedica(Long idAtencion, Long idHistoria, LocalDate fecha, LocalTime hora,
                          String diagnostico, String tratamiento, Cita cita, Medico medico,
                          List<MedicamentoCesta> recetaMedica, List<AnalisisCesta> analisisClinicos) {
        this.idAtencion = idAtencion;
        this.idHistoria = idHistoria;
        this.fecha = fecha;
        this.hora = hora;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.cita = cita;
        this.medico = medico;
        this.recetaMedica = recetaMedica;
        this.analisisClinicos = analisisClinicos;
    }

    public Long getIdAtencion() { return idAtencion; }
    public void setIdAtencion(Long idAtencion) { this.idAtencion = idAtencion; }
    public Long getIdHistoria() { return idHistoria; }
    public void setIdHistoria(Long idHistoria) { this.idHistoria = idHistoria; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
    public String getTratamiento() { return tratamiento; }
    public void setTratamiento(String tratamiento) { this.tratamiento = tratamiento; }
    public Cita getCita() { return cita; }
    public void setCita(Cita cita) { this.cita = cita; }
    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }
    public List<MedicamentoCesta> getRecetaMedica() { return recetaMedica; }
    public void setRecetaMedica(List<MedicamentoCesta> recetaMedica) { this.recetaMedica = recetaMedica; }
    public List<AnalisisCesta> getAnalisisClinicos() { return analisisClinicos; }
    public void setAnalisisClinicos(List<AnalisisCesta> analisisClinicos) { this.analisisClinicos = analisisClinicos; }
}
