package centromedico.MicroPersonal;

public class EntradaPersonal {

    private String dni;
    private String password;

    public EntradaPersonal() {
    }

    public EntradaPersonal(String dni, String password) {
        this.dni = dni;
        this.password = password;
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
