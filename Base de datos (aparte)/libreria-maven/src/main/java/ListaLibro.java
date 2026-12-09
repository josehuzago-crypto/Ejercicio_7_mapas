import java.sql.*;

public class ListaLibro {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/libreria";
        String usuario = "root";
        String contrasena = "TU_CONTRASEÑA";

        //String sql = "SELECT titulo, autor, existencias FROM libro";
        String sql = "SELECT l.titulo, l.autor, l.existencias, "
                + "e.nombre AS editorial "
                + "FROM libro l "
                + "INNER JOIN editorial e ON l.id_editorial = e.id_editorial";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             //Statement lleva la consulta a MySQL, recoge y entrega a MySQL
             Statement sentencia = conexion.createStatement();

             //ResultSet en la table que regresa
             ResultSet resultado = sentencia.executeQuery(sql)) {//Metodo executeQuery ejecuta las consultas

            //Se repite una vez por libro y se detienen una vez que acaba
            while (resultado.next()) {//Avanza a la soguiente fila y devuelve TRUE si sí hay fila

                //Con mismo objeto "resultado" lee columnas de la fila actual
                String titulo = resultado.getString("titulo");//NOmbre entre comillas axactamente igual que en la
                String autor = resultado.getString("autor");//base de datos
                int existencias = resultado.getInt("existencias");
                String editorial = resultado.getString("editorial");
                //System.out.println(titulo + " | " + autor + " | Existencias: " + existencias);
                System.out.println(titulo + " | " + autor + " | " + editorial + " | Existencias: " + existencias);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }




    }
}
