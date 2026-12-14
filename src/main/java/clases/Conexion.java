package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

	private static final String URL = "jdbc:mysql://localhost:3306/gestion_usuarios?useSSL=false&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
	private static final String USER = "gestion_user";
	private static final String PASSWORD = "gestion123";

	public static Connection getConexion() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			throw new SQLException("No se encontró el driver JDBC de MySQL.", e);
		}
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}