package centromedico.MicroCompProgramacionHorario;

public class Personal {

    private Long idPersonal;
    private String nombre;
    private String dni;
    private String password;

    public Personal() {
    }

    public Personal(Long idPersonal, String nombre, String dni, String password) {
        this.idPersonal = idPersonal;
        this.nombre = nombre;
        this.dni = dni;
        this.password = password;
    }

    public Long getIdPersonal() {
        return idPersonal;
    }

    public void setIdPersonal(Long idPersonal) {
        this.idPersonal = idPersonal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
