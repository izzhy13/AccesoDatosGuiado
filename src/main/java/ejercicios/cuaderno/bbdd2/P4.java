package ejercicios.cuaderno.bbdd2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class P4 {
	
	public static boolean borrarProducto(Connection cn, String ref) {
		String sql = "DELETE FROM producto WHERE referencia = (?)";
		try (PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setString(1, ref);
			
			return (ps.executeUpdate() == 1) ? true : false;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		//nunca va a llegar aqui
		return false;
	}
	
	public static void main(String[] args) throws SQLException {
		String sql = "INSERT INTO producto (referencia, nombre, tipo, precio) VALUES(?,?,?,?)";
		try(Connection cn = Bd.conexion()) {
			System.out.println(borrarProducto(cn, "PROD-001")? "Borrado" : "El producto no existe");
			System.out.println(borrarProducto(cn, "PROD-004")? "Borrado" : "El producto no existe");
			System.out.println(borrarProducto(cn, "PROD-001")? "Borrado" : "El producto no existe");
		}
	}
}
