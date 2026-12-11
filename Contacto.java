package modelo;

/**
 * @author IAN-B
 * @version ZX
 * Clase de contacto simple, atributos, getters y setters
 * + fecha
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Contacto {

    private static final DateTimeFormatter FECHA_FMT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String nombre;
    private String apellidos;
    private String telefono;
    private String email;
    private String direccion;
    private LocalDate fechaNacimiento;

    public Contacto(String nombre, String apellidos, String telefono,
                    String email, String direccion, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre()             { return nombre; }
    public String getApellidos()          { return apellidos; }
    public String getTelefono()           { return telefono; }
    public String getEmail()              { return email; }
    public String getDireccion()          { return direccion; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }

    public void setNombre(String nombre)        { this.nombre = nombre; }
    public void setApellidos(String apellidos)  { this.apellidos = apellidos; }
    public void setTelefono(String telefono)    { this.telefono = telefono; }
    public void setEmail(String email)          { this.email = email; }
    public void setDireccion(String direccion)  { this.direccion = direccion; }
    public void setFechaNacimiento(LocalDate f) { this.fechaNacimiento = f; }


    @Override
    public String toString() {
        return String.format("%-12s %-15s %-10s %-25s %-20s %s",
                nombre, apellidos, telefono, email, direccion,
                fechaNacimiento.format(FECHA_FMT));
    }
}