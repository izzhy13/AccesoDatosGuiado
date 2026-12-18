package laboratorio;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Cada sentencia con el método equivocado, y con execute(). */
public class QueEjecuto {
	// Un UPDATE inofensivo: deja cada valor como estaba
	static final String MODIFICAR =
			"UPDATE modulo SET plazas_libres = plazas_libres WHERE curso = 1";
	
	static final String CONSULTAR = "SELECT count(*) FROM alumno";
	
	public static void main(String[] args) throws SQLException {
		try (Connection cn = Bd.conexion();
				Statement st = cn.createStatement()) {
			System.out.println("1. executeQuery con un UPDATE");
			
			try {
				st.executeQuery(MODIFICAR);
			} catch (SQLException e) {
				System.out.println(" " + e.getMessage());
			}
			
			System.out.println("2. executeUpdate con un SELECT");
			
			try {
				st.executeUpdate(CONSULTAR);
			} catch (SQLException e) {
				System.out.println(" " + e.getMessage());
			}
			
			System.out.println("3. execute con las dos");
			
			for (String sql : new String[] {CONSULTAR, MODIFICAR}) {
				boolean hayFilas = st.execute(sql); // ¿devolvió filas?
				
				if (hayFilas) {
					
					try (ResultSet rs = st.getResultSet()) {
						rs.next();
						System.out.println(" true -> getResultSet(): " + rs.getInt(1) + " alumnos");
					}
					
				} else {
					System.out.println(" false -> getUpdateCount(): "+ st.getUpdateCount() + " filas modificadas");
				}
			}
		}
	}
}