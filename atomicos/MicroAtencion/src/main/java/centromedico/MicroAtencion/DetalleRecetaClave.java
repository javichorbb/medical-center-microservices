package centromedico.MicroAtencion;

import java.io.Serializable;
import java.util.Objects;

public class DetalleRecetaClave implements Serializable {

    private Long idAtencion;
    private Long idMedicamento;

    public DetalleRecetaClave() {}

    public DetalleRecetaClave(Long idAtencion, Long idMedicamento) {
        this.idAtencion = idAtencion;
        this.idMedicamento = idMedicamento;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleRecetaClave that)) return false;
        return Objects.equals(idAtencion, that.idAtencion) && Objects.equals(idMedicamento, that.idMedicamento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAtencion, idMedicamento);
    }
}
