package laboratorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

/** La clave que pone el gestor llega dentro de un ResultSet. */
public class ClaveGenerada {
	static final String INSERTAR = """
			INSERT INTO alumno (nia, nombre, apellidos, fecha_nacimiento)
			VALUES (?, 'Prueba', 'Laboratorio', DATE '2006-05-05')""";
	
	public static void main(String[] args) throws SQLException {
		try (Connection cn = Bd.conexion()) {
			
			// 1. Pedir las claves generadas
			try (PreparedStatement ps = cn.prepareStatement(INSERTAR,
					Statement.RETURN_GENERATED_KEYS)) {
				ps.setString(1, "LAB0001");
				ps.executeUpdate();
				try (ResultSet claves = ps.getGeneratedKeys()) {
					try {
						System.out.println("Sin next(): "
								+ claves.getInt("id"));
					} catch (SQLException e) {
						System.out.println("Sin next(): " + e.getMessage());
					}
					
					claves.next();
					ResultSetMetaData md = claves.getMetaData();
					System.out.print("Columnas que trae:");
					
					for (int i = 1; i <= md.getColumnCount(); i++) {
						System.out.print(" " + md.getColumnName(i));
					}
					System.out.println();
					System.out.println("id nuevo: " + claves.getInt("id"));
				}
			}
			
			// 2. Pedir solo la columna que interesa
			try (PreparedStatement ps = cn.prepareStatement(INSERTAR,
					new String[] {"id"})) {
				ps.setString(1, "LAB0002");
				ps.executeUpdate();
				try (ResultSet claves = ps.getGeneratedKeys()) {
					claves.next();
					System.out.println("Pidiendo solo \"id\": "
							+ claves.getMetaData().getColumnCount()
							+ " columna, valor " + claves.getInt(1));
				}
			}
			
			// 3. La forma de PostgreSQL: RETURNING, y se lee como una consulta
			try (PreparedStatement ps = cn.prepareStatement(
					INSERTAR + " RETURNING id, nia")) {
				ps.setString(1, "LAB0003");
				try (ResultSet rs = ps.executeQuery()) {
					rs.next();
					System.out.println("Con RETURNING: id " + rs.getInt("id")
					+ ", nia " + rs.getString("nia"));
				}
			}
			
			// Dejar la base como estaba
			try (Statement st = cn.createStatement()) {
				int n = st.executeUpdate(
						"DELETE FROM alumno WHERE nia LIKE 'LAB%'");
				System.out.println("Alumnos de prueba borrados: " + n);
			}
		}
	}
}