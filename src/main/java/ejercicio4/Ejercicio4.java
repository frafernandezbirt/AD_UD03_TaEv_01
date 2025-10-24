/******************************************************************************************************************

  Nombre:   Fco. Javier Fernández Rodrigo
  Fecha:    24/10/2025
  Modulo:   Acceso a datos.
  UD:       UD3 Manejo de conectores.
  Tarea:    Tarea Evaluación 01.

  Ejercicio 4:	Crea un programa Java que consulte la cantidad de asistentes a un evento específico
				utilizando la función almacenada obtener_numero_asistentes.

*******************************************************************************************************************/

// Este programa se llama Ejercicio 1 y está dentro del paquete "ejercicio1".
package ejercicio4;
// Clases necesaria para trabajar con la BBDD.
import java.sql.Connection;
import java.sql.DriverManager;
// Clase para prepara la consulta SQL.
import java.sql.PreparedStatement;
// Clase para leer el resultado de la consulta.
import java.sql.ResultSet;
// Clase para manejar posibles errores.
import java.sql.SQLException;
// Importa constantes para definir tipos de datos SQL
import java.sql.Types;
import java.util.Scanner;
// Permite ejecutar funciones o procedimiento almacenados en la BBDD.
import java.sql.CallableStatement;


public class Ejercicio4 {

	public static void main(String[] args) throws SQLException {
    	//Datos necesarios para conectarse la BBDD.
        String url = "jdbc:mysql://localhost:3306/dbeventos";
        String user = "dbeventos";
        String password = "dbeventos";
        // Se crea el objeto Scanner para leer los datos desde consola.
        //Scanner leerTeclado = new Scanner(System.in);

    	String consulta = "SELECT * FROM dbeventos.eventos";
    	String funcionAlmacenada = "{ ? = call obtener_numero_asistentes(?) }";
        // Se establece la conexión con la BBDD.
        try(Connection conn = DriverManager.getConnection(url, user, password);
        	// Se hace la consulta.
            PreparedStatement stmt = conn.prepareStatement(consulta);
        	// Se guardan los resultados.
            ResultSet rs = stmt.executeQuery();
            // Se introduce aquí para que se cierre automaticamente con el resto.
        	Scanner leerTeclado = new Scanner(System.in)) {
    			System.out.println("Lista de eventos:");
    			// Bucle para imprimir por consola la lista de eventos.
                while (rs.next()) {
                    int numeroEvento = rs.getInt("id_evento");
                    String nombreEvento = rs.getString("nombre_evento");
                    System.out.println(numeroEvento + ". " + nombreEvento);
                }
	        System.out.println("");
	        // Pregunta el id del evento, para guardar en un variable.
	        System.out.println("Introduce el ID del evento para consultar la cantidad de asistentes:");
	        int idEvento = leerTeclado.nextInt();
	        // Llamada a la función almacenada.
	        CallableStatement cs = conn.prepareCall(funcionAlmacenada);
	        // Parámetro de salida
	        cs.registerOutParameter(1, Types.INTEGER);
	        // Parámetro de entrada
	        cs.setInt(2,  idEvento);
	        // Ejecuata la función.
	        cs.execute();
	        // Recojo el valor.
	        int numeroAsistentes = cs.getInt(1);
	        // impime el resultado.
	        System.out.println("El numero de asistentes para el evento seleccionado es : " + numeroAsistentes);
        }
	}
}
