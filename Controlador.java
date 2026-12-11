package controlador;

/**
 * @author IAN-B
 * @version ZX
 * Clase que controla la información ingresada a la base de datos antes de ser enviada al DAO
 */

import datos.ContactoDAO;
import modelo.Contacto;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.regex.Pattern;

public class Controlador {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");
    
    private static final Pattern TELEFONO_PATTERN = Pattern.compile("^\\d{7,12}$");
    
    private static final DateTimeFormatter FECHA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final ContactoDAO dao;

    public Controlador() {
        this.dao = new ContactoDAO();
    }
    public static class ContactoDuplicadoException extends Exception {
        public ContactoDuplicadoException(String msg) { super(msg); }
    }
    public static class ContactoNoEncontradoException extends Exception {
        public ContactoNoEncontradoException(String msg) { super(msg); }
    }
    public static class DatoInvalidoException extends Exception {
        public DatoInvalidoException(String msg) { super(msg); }
    }

    private void validarNombre(String texto, String campo) throws DatoInvalidoException {
        if (texto == null || texto.trim().length() < 3 || !texto.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
            throw new DatoInvalidoException("El campo " + campo + " debe tener al menos 3 letras y no contener números ni símbolos.");
        }
    }

    private void validarEmail(String email) throws DatoInvalidoException {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new DatoInvalidoException("Email inválido. Asegúrate de que tenga un formato correcto (ejemplo@dominio.com).");
        }
    }

    private void validarTelefono(String telefono) throws DatoInvalidoException {
        if (telefono == null || !TELEFONO_PATTERN.matcher(telefono).matches()) {
            throw new DatoInvalidoException("Teléfono inválido. Debe contener entre 7 y 12 dígitos numéricos.");
        }
    }

    public LocalDate validarFecha(String fecha) throws DatoInvalidoException {
        try {
            LocalDate f = LocalDate.parse(fecha, FECHA_FMT);
            if (f.isAfter(LocalDate.now())) {
                throw new DatoInvalidoException("La fecha de nacimiento no puede ser futura.");
            }
            return f;
        } catch (DateTimeParseException e) {
            throw new DatoInvalidoException("Formato de fecha inválido. Debe ser dd/MM/yyyy (ejemplo: 15/05/1990).");
        }
    }

    
    public void agregarContacto(Contacto c) throws DatoInvalidoException, ContactoDuplicadoException {
        validarNombre(c.getNombre(), "Nombre");
        validarNombre(c.getApellidos(), "Apellidos");
        validarEmail(c.getEmail());
        validarTelefono(c.getTelefono());
        
        if (!dao.insertar(c)) {
            throw new ContactoDuplicadoException("Error al insertar. Es posible que el email ya esté registrado en la agenda.");
        }
    }

    public void modificarContacto(String emailOriginal, Contacto nuevo) throws ContactoNoEncontradoException, DatoInvalidoException {
        validarNombre(nuevo.getNombre(), "Nombre");
        validarNombre(nuevo.getApellidos(), "Apellidos");
        validarEmail(nuevo.getEmail());
        validarTelefono(nuevo.getTelefono());
        
        if (!dao.modificar(emailOriginal, nuevo)) {
            throw new ContactoNoEncontradoException("No se pudo modificar. No existe ningún contacto con el email: " + emailOriginal);
        }
    }

    public void eliminarContacto(String email) throws ContactoNoEncontradoException {
        if (!dao.eliminar(email)) {
            throw new ContactoNoEncontradoException("No se pudo eliminar. No existe ningún contacto con el email: " + email);
        }
    }

    public List<Contacto> listar()                  { return dao.listarTodos(); }
    public List<Contacto> buscarPorNombre(String t) { return dao.buscarPorNombre(t); }
    public List<Contacto> cumpleaniosEnMes(int mes) { return dao.cumpleaniosEnMes(mes); }
}