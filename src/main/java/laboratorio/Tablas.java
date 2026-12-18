package laboratorio;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Lo que la base dice de sí misma también llega en un ResultSet. */
public class Tablas {
	public static void main(String[] args) throws SQLException {
		try (Connection cn = Bd.conexion()) {
			DatabaseMetaData bd = cn.getMetaData();
			try (ResultSet rs = bd.getTables(null, "public", "%",
					new String[] {"TABLE"})) {
				System.out.println("Columnas de este ResultSet: "
						+ rs.getMetaData().getColumnCount());
				while (rs.next()) {
					System.out.println(" " + rs.getString("TABLE_NAME"));
				}
			}
		}
	}
}