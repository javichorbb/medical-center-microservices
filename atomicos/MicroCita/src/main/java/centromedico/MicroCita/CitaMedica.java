package centromedico.MicroCita;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCita;
    private Long idProgramacion;
    private Long idFranja;
    private Long idHistoria;
    private String estado;

    public CitaMedica() {
    }

    public CitaMedica(Long idCita, Long idProgramacion, Long idFranja, Long idHistoria, String estado) {
        this.idCita = idCita;
        this.idProgramacion = idProgramacion;
        this.idFranja = idFranja;
        this.idHistoria = idHistoria;
        this.estado = estado;
    }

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
