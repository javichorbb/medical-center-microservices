package centromedico.MicroCompHistoria;

import java.time.LocalDate;

public class Entrada {
    private Long idEnfermera;
    private Long idPaciente;
    private String nombre;
    private String dni;
    private String genero;
    private String telefono;
    private LocalDate fechaNacimiento;

    public Entrada() {}

    public Long getIdEnfermera() { return idEnfermera; }
    public void setIdEnfermera(Long idEnfermera) { this.idEnfermera = idEnfermera; }
    public Long getIdPaciente() { return idPaciente; }
    public void setIdPaciente(Long idPaciente) { this.idPaciente = idPaciente; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
}
