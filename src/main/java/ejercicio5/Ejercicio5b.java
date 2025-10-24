package ejercicio5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Ejercicio5b {

	public static void main(String[] args) throws ClassNotFoundException {
		String url = "jdbc:mysql://127.0.0.1:3306/dbeventos";
		String user = "dbeventos";
		String password = "dbeventos";

        // Si la conexión es valida devuelve true.
		try (Connection conn =  DriverManager.getConnection(url, user, password)) {
		    System.out.println("Conexión :" + (conn.isValid(0)));
		} catch (SQLException e) {
		    System.err.println("Error: " + e.getMessage());
		}
	}
}
