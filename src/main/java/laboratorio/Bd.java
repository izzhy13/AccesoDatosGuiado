package laboratorio;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class Bd {

	private static final Properties CFG = new Properties();

	static {
		try (Reader r = Files.newBufferedReader(Path.of("centro.properties"), StandardCharsets.UTF_8)) {
			CFG.load(r);
		} catch (IOException e) {
			throw new UncheckedIOException("No se pudo leer centro.properties", e);
		}
	}

	private Bd() { 
		
	}

	public static Connection conexion() throws SQLException {
		return DriverManager.getConnection(
				CFG.getProperty("centro.url").strip(),
				CFG.getProperty("centro.usuario").strip(),
				CFG.getProperty("centro.clave").strip());
	}
}
