package laboratorio;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/** Un mando para mover el cursor a mano y ver dónde queda. */
public class Mando {
	static final String SQL = """
			SELECT m.codigo, m.nombre
			FROM modulo m JOIN ciclo c ON c.id = m.ciclo_id
			WHERE c.codigo = 'IFC302' AND m.curso = 2
			ORDER BY m.codigo""";
	
	/** Ejecuta una orden y devuelve lo que devolvió el método. */
	static String mover(ResultSet rs, String orden) throws SQLException {
		String[] p = orden.trim().split("\\s+");
		return switch (p[0]) {
		case "s" -> "next() -> " + rs.next();
		case "a" -> "previous() -> " + rs.previous();
		case "p" -> "first() -> " + rs.first();
		case "u" -> "last() -> " + rs.last();
		case "ir" -> "absolute(" + p[1] + ") -> "
		+ rs.absolute(Integer.parseInt(p[1]));
		case "mover" -> "relative(" + p[1] + ") -> "
		+ rs.relative(Integer.parseInt(p[1]));
		case "inicio" -> { rs.beforeFirst(); yield "beforeFirst()"; }
		case "fin" -> { rs.afterLast(); yield "afterLast()"; }
		default -> "orden desconocida";
		};
	}
	
	/** Dice dónde está el cursor y, si está sobre una fila, la lee. */
	static String donde(ResultSet rs) throws SQLException {
		if (rs.isBeforeFirst()) {
			return "antes de la primera fila";
		}
		if (rs.isAfterLast()) {
			return "después de la última fila";
		}
		return "fila " + rs.getRow() + ": " + rs.getString("codigo") + " "
		+ rs.getString("nombre");
	}
	
	public static void main(String[] args) throws SQLException {
		boolean soloAvanza = args.length > 0 && args[0].equals("solo");
		int tipo = soloAvanza ? ResultSet.TYPE_FORWARD_ONLY
				: ResultSet.TYPE_SCROLL_INSENSITIVE;
		Scanner teclado = new Scanner(System.in);
		
		try (Connection cn = Bd.conexion();
				Statement st = cn.createStatement(tipo,
						ResultSet.CONCUR_READ_ONLY);
				ResultSet rs = st.executeQuery(SQL)) {
			System.out.println(
					"Órdenes: s a p u ir N mover N inicio fin salir");
			System.out.println("Al empezar: " + donde(rs));
			
			while (true) {
				System.out.print("> ");
				if (!teclado.hasNextLine()) {
					break;
				}
				String orden = teclado.nextLine();
				if (orden.isBlank()) {
					continue;
				}
				if (orden.equals("salir")) {
					break;
				}
				
				try {
					System.out.println(" " + mover(rs, orden));
					System.out.println(" " + donde(rs));
				} catch (SQLException e) {
					System.out.println(" ERROR: " + e.getMessage());
				}
			}
		}
	}
}
