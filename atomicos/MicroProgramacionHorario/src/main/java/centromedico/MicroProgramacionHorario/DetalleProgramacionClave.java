package centromedico.MicroProgramacionHorario;

import java.io.Serializable;
import java.util.Objects;

public class DetalleProgramacionClave implements Serializable {

    private Long idProgramacion;
    private Long idFranja;

    public DetalleProgramacionClave() {
    }

    public DetalleProgramacionClave(Long idProgramacion, Long idFranja) {
        this.idProgramacion = idProgramacion;
        this.idFranja = idFranja;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleProgramacionClave that)) return false;
        return Objects.equals(idProgramacion, that.idProgramacion) && Objects.equals(idFranja, that.idFranja);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProgramacion, idFranja);
    }
}
