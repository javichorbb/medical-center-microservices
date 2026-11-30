package centromedico.MicroAtencion;

import java.io.Serializable;
import java.util.Objects;

public class DetalleAnalisisClave implements Serializable {

    private Long idAtencion;
    private Long idAnalisis;

    public DetalleAnalisisClave() {}

    public DetalleAnalisisClave(Long idAtencion, Long idAnalisis) {
        this.idAtencion = idAtencion;
        this.idAnalisis = idAnalisis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleAnalisisClave that)) return false;
        return Objects.equals(idAtencion, that.idAtencion) && Objects.equals(idAnalisis, that.idAnalisis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAtencion, idAnalisis);
    }
}
