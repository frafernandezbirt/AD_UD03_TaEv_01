/******************************************************************************************************************

  Nombre:   Fco. Javier Fernández Rodrigo
  Fecha:    24/10/2025
  Modulo:   Acceso a datos.
  UD:       UD3 Manejo de conectores.
  Tarea:    Tarea Evaluación 01.

  Ejercicio 2:	Crea un programa Java que te permita modificar el nombre de una asistente.
  				En caso de dejar en blanco no se modifica nada.

*******************************************************************************************************************/

// Este programa se llama Ejercicio 1 y está dentro del paquete "ejercicio1".
package ejercicio2;
// Clases necesaria para trabajar con la BBDD.
import java.sql.Connection;
import java.sql.DriverManager;
// Clase para prepara la consulta SQL.
import java.sql.PreparedStatement;
// Clase para leer el resultado de la consulta.
import java.sql.ResultSet;
// Clase para manejar posibles errores.
import java.sql.SQLException;
import java.util.Scanner;


public class Ejercicio2 {

	public static void main(String[] args) throws SQLException {
    	//Datos necesarios para conectarse la BBDD.
        String url = "jdbc:mysql://localhost:3306/dbeventos";
        String user = "dbeventos";
        String password = "dbeventos";
        // Se crea el objeto Scanner para leer los datos desde consola.
        Scanner leerTeclado = new Scanner(System.in);
        // Se establece la conexión con la BBDD.
        try(Connection conn = DriverManager.getConnection(url, user, password)){
    		System.out.println("Introduce el DNI del asistente: ");
        	String dni = pedirDato(leerTeclado);
        	// Consulta SQL que devuelve el nombre del asistente con el dni.
            String consulta = "SELECT nombre FROM asistentes WHERE dni = ?";
            // Se hace la consulta.
            PreparedStatement psConsulta = conn.prepareStatement(consulta);
            psConsulta.setString(1, dni);
            // Se guarda el resultado.
            ResultSet rs = psConsulta.executeQuery();
            // Se muestra el nombre del asistente si este existe.Si no existe se comunica.
            if (rs.next()) {
                String nombreActual = rs.getString("nombre");
                System.out.println("Nombre actual: " + nombreActual);
                System.out.println("Introduce el nuevo nombre (deja en blanco para no modificar): ");
                String nuevoNombre = pedirDato(leerTeclado);
                // Se cierra el Scanner tan pronto termino de necesitarlo.
                leerTeclado.close();
                // Se maneja el cambio de nombre, si se deja en blanco no se hace nada.
                if (nuevoNombre.isEmpty()) {
                	System.out.println("No se modifico el nombre");
                // De lo contrario, se modifica con sentencia SQL "actualización".
                } else {
                    String actualizacion = "UPDATE asistentes SET nombre = ? WHERE dni = ?";
                    PreparedStatement psUpdate = conn.prepareStatement(actualizacion);
                    psUpdate.setString(1, nuevoNombre);
                    psUpdate.setString(2, dni);

                    System.out.println("Nombre actualizado correctamente.");

                }
            } else {
            	System.out.println("No se encontró ningún asistente con ese DNI.");
            }
        }
	}
	// Metodo sencillo para adquirir el dato necesario para la consulta correspondiente.
	public static String pedirDato(Scanner teclado) {
		String dato = teclado.nextLine();
		return dato;
	}
}
