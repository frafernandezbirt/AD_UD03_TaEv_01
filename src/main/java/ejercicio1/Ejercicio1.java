/******************************************************************************************************************

  Nombre:   Fco. Javier Fernández Rodrigo
  Fecha:    24/10/2025
  Modulo:   Acceso a datos.
  UD:       UD3 Manejo de conectores.
  Tarea:    Tarea Evaluación 01.

  Ejercicio 1:	Crea un programa Java que muestre por pantalla un listado de eventos,
  junto con el número de asistentes, ubicación y dirección

*******************************************************************************************************************/
// Este programa se llama Ejercicio 1 y está dentro del paquete "ejercicio1".
package ejercicio1;
// Clases necesaria para trabajar con la BBDD.
import java.sql.Connection;
import java.sql.DriverManager;
// Clase para prepara la consulta SQL.
import java.sql.PreparedStatement;
// Clase para leer el resultado de la consulta.
import java.sql.ResultSet;
// Clase para manejar posibles errores.
import java.sql.SQLException;

public class Ejercicio1 {

    public static void main(String[] args) {
    	//Datos necesarios para conectarse la BBDD.
        String url = "jdbc:mysql://localhost:3306/dbeventos";
        String user = "dbeventos";
        String password = "dbeventos";
        //Consulta SQL para obtner los datos desde la BBDD.
        String sql = """
            SELECT
                e.nombre_evento,
                COUNT(ae.dni) AS asistentes,
                u.nombre AS ubicacion,
                u.direccion
            FROM eventos e
            JOIN ubicaciones u ON e.id_ubicacion = u.id_ubicacion
            LEFT JOIN asistentes_eventos ae ON e.id_evento = ae.id_evento
            GROUP BY e.id_evento
            ORDER BY e.nombre_evento DESC;
        """;
        // Conexión a la BBDD.
        try (Connection conn = DriverManager.getConnection(url, user, password);
        	 // Se hace la consulta.
             PreparedStatement stmt = conn.prepareStatement(sql);
        	 // Se guardan los resultados.
             ResultSet rs = stmt.executeQuery()) {
        	// Cabecera para mostrar el resultado, según formato a ojo.
            System.out.println("Evento                       | Asistentes | Ubicación                        | Dirección");
            System.out.println("---------------------------------------------------------------------------------------------------------");
            // Mientra hay datos los va mostrando.
            while (rs.next()) {
                String evento = rs.getString("nombre_evento");
                int asistentes = rs.getInt("asistentes");
                String ubicacion = rs.getString("ubicacion");
                String direccion = rs.getString("direccion");
                // formato para mostrar el resultado.
                System.out.printf("%-28s | %-10d | %-32s | %s%n",
                    evento, asistentes, ubicacion, direccion);
            }
          // En caso de error muestra el mensaje que informa sobre dicho error.
        } catch (SQLException e) {
            System.err.println("Error al conectar o consultar la base de datos: " + e.getMessage());
        }
    }
}