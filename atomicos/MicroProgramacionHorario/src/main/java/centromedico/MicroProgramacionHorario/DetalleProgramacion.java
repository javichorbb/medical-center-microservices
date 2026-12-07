package centromedico.MicroProgramacionHorario;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;

@Entity
@IdClass(DetalleProgramacionClave.class)
public class DetalleProgramacion {

    @Id
    private Long idProgramacion;
    @Id
    private Long idFranja;
    private String estado = "DISPONIBLE";

    public DetalleProgramacion() {
    }

    public DetalleProgramacion(Long idProgramacion, Long idFranja, String estado) {
        this.idProgramacion = idProgramacion;
        this.idFranja = idFranja;
        this.estado = (estado != null && !estado.isBlank()) ? estado : "DISPONIBLE";
    }

    public Long getIdProgramacion() { return idProgramacion; }
    public void setIdProgramacion(Long idProgramacion) { this.idProgramacion = idProgramacion; }
    public Long getIdFranja() { return idFranja; }
    public void setIdFranja(Long idFranja) { this.idFranja = idFranja; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
