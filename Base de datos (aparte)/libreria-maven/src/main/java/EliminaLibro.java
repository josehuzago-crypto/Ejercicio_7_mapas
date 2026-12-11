import java.sql.*;

public class EliminaLibro {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/libreria";
        String usuario = "root";
        String contrasena = "TU_CONTRASEÑA";
        String sqlDelete = "DELETE FROM libro WHERE titulo = ?";
        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement sentencia = conexion.prepareStatement(sqlDelete)) {
            sentencia.setString(1, "Libro de prueba");
            int filas = sentencia.executeUpdate();
            System.out.println("Libros eliminados: " + filas);
            // Verificacion: buscar ese mismo titulo otra vez
            String sqlSelect = "SELECT titulo FROM libro WHERE titulo = ?";
            try (PreparedStatement consulta = conexion.prepareStatement(sqlSelect)) {
                consulta.setString(1, "Libro de prueba");
                ResultSet resultado = consulta.executeQuery();
                if (resultado.next()) {
                    System.out.println("OJO: el libro de prueba sigue ahi.");
                } else {
                    System.out.println("Verificado: el libro de prueba ya no esta.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
