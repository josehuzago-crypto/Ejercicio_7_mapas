import java.sql.*;

public class InsertaLibro {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/libreria";
        String usuario = "root";
        String contrasena = "TU_CONTRASEÑA";
        String sql = "INSERT INTO libro " + "(id_libro,titulo, autor, anioPublicado, existencias, id_editorial) " + "VALUES (? ,?, ?, ?, ?, ?)";
        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
            PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1,5);
            sentencia.setString(2, "Aura");
            sentencia.setString(3, "Carlos Fuentes");
            sentencia.setInt(4, 1962);
            sentencia.setInt(5, 3);
            sentencia.setInt(6, 3);
            int filas = sentencia.executeUpdate();
            System.out.println("Libros insertados: " + filas);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    } }
