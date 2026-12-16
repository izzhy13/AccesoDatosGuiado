package ejercicios.cuaderno.bbdd2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class P3 {
	
	public static int insertar(Connection cn, Producto p) throws SQLException {
		String sql = "INSERT INTO producto (referencia, nombre, tipo, precio) VALUES(?,?,?,?)";
		try (PreparedStatement ps = 
				cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS )){
			ps.setString(1, p.getReferencia());
			ps.setString(2, p.getNombre());
			ps.setString(3, p.getTipo());
			ps.setDouble(4, p.getPrecio());

			System.out.println(ps.executeUpdate());
			try(ResultSet rs = ps.getGeneratedKeys()){
				rs.next();
				return rs.getInt("id");
			}
		}
	}
	
	public static void main(String[] args) throws SQLException {
		Producto p1=new Producto("PROD-001", "aaa", "bbb", 50);
		Producto p2=new Producto("PROD-002", "aaa", "bbb", 50);
		Producto p3=new Producto("PROD-003", "aaa", "bbb", 50);

		try(Connection cn = Bd.conexion()){
			int clave1 = insertar(cn, p1);
			int clave2 = insertar(cn, p2);
			int clave3 = insertar(cn, p3);
			
			System.out.println(clave1 + " " + clave2 + " " + clave3);
		}
	}

}
