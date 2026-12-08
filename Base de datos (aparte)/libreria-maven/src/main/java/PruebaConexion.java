import java.sql.Connection;
import java.sql.DriverManager;

public class PruebaConexion {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/libreria";
        String usuario = "root";
        String contrasena = "TU_CONTRASENA";
        try {
            Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("Conexión exitosa a libreria");
            conexion.close();
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}