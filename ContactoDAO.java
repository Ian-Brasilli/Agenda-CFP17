package datos;

/**
 * @author IAN-B
 * @version ZX
 * DAO único, se encarga de mover la información de la base al programa
 */

import modelo.Contacto;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContactoDAO {

    public boolean insertar(Contacto c) {
        String sql = "INSERT INTO contactos (nombre, apellidos, telefono, email, direccion, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellidos());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getDireccion());
            ps.setDate(6, Date.valueOf(c.getFechaNacimiento()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }
    
    public List<Contacto> listarTodos() {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM contactos ORDER BY apellidos, nombre";
        try (Connection con = ConexionDB.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearContacto(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
    
    public boolean eliminar(String email) {
        String sql = "DELETE FROM contactos WHERE email = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
    
    public boolean modificar(String emailOriginal, Contacto c) {
        String sql = "UPDATE contactos SET nombre=?, apellidos=?, telefono=?, email=?, direccion=?, fecha_nacimiento=? WHERE email=?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellidos());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getDireccion());
            ps.setDate(6, Date.valueOf(c.getFechaNacimiento()));
            ps.setString(7, emailOriginal);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public List<Contacto> buscarPorNombre(String texto) {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM contactos WHERE nombre LIKE ? OR apellidos LIKE ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String busqueda = "%" + texto + "%";
            ps.setString(1, busqueda);
            ps.setString(2, busqueda);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearContacto(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar: " + e.getMessage());
        }
        return lista;
    }

    public List<Contacto> cumpleaniosEnMes(int mes) {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM contactos WHERE MONTH(fecha_nacimiento) = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, mes);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearContacto(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar cumpleaños: " + e.getMessage());
        }
        return lista;
    }

    private Contacto mapearContacto(ResultSet rs) throws SQLException {
        return new Contacto(
            rs.getString("nombre"),
            rs.getString("apellidos"),
            rs.getString("telefono"),
            rs.getString("email"),
            rs.getString("direccion"),
            rs.getDate("fecha_nacimiento").toLocalDate()
        );
    }
}