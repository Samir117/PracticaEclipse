package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

import javax.swing.JOptionPane;

public class Conexion {

	private Connection conector = null;

	private String usuario = "admin";
	private String password = "1234";
	private String ip = "localhost";
	private String puerto = "3306";
	private String db = "clinica";

	String cadena = "jdbc:mysql://" + ip + ":" + puerto + "/" + db;

	public Connection conectar() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conector = DriverManager.getConnection(cadena, usuario, password);
			return conector;

		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}
		return null;

	}

}
