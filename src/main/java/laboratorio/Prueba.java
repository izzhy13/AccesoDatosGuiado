package laboratorio;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Prueba {
	public static void main(String[] args) throws SQLException {
		try (Connection cn = Bd.conexion();
				Statement st = cn.createStatement();
				ResultSet rs = st.executeQuery("SELECT count(*) FROM alumno")) {
			rs.next();
			System.out.println("Alumnos: " + rs.getInt(1));
		}
	}
}