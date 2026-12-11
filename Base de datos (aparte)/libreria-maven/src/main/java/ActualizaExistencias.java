import java.sql.*;

public class ActualizaExistencias {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/libreria";
        String usuario = "root";
        String contrasena = "TU_CONTRASEÑA";
        String sqlUpdate = "UPDATE libro SET existencias = ? WHERE id_libro = ?";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena); PreparedStatement sentencia = conexion.prepareStatement(sqlUpdate)) {
            sentencia.setInt(1, 6);
            sentencia.setInt(2, 4);
            int filas = sentencia.executeUpdate();
            System.out.println("Libros actualizados: " + filas);            // Verificacion: leer de vuelta ese mismo libro
            String sqlSelect = "SELECT titulo, existencias FROM libro WHERE id_libro = ?";
            try (PreparedStatement consulta = conexion.prepareStatement(sqlSelect)) {
                consulta.setInt(1, 4);
                ResultSet resultado = consulta.executeQuery();
                if (resultado.next()) {
                    System.out.println(resultado.getString("titulo") + " | Existencias: " + resultado.getInt("existencias"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
