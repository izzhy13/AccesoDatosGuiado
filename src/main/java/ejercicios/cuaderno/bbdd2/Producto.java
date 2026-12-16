package ejercicios.cuaderno.bbdd2;

public class Producto {
	private String referencia;
	private String nombre;
	private String tipo;
	private double precio;
	private int stock;
	private int stock_minimo;
	private String descripcion;
	
	public Producto(String referencia, String nombre, String tipo, double precio) {
		this.referencia = referencia;
		this.nombre = nombre;
		this.tipo = tipo;
		this.precio = precio;
		this.stock = 0;
		this.stock_minimo = 0;
		this.descripcion = null;
	}
	
	public Producto(String referencia, String nombre, String tipo, double precio, int stock, int stock_minimo,
			String descripcion) {
		this.referencia = referencia;
		this.nombre = nombre;
		this.tipo = tipo;
		this.precio = precio;
		this.stock = stock;
		this.stock_minimo = stock_minimo;
		this.descripcion = descripcion;
	}

	public String getReferencia() {
		return referencia;
	}

	public String getNombre() {
		return nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public double getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}

	public int getStock_minimo() {
		return stock_minimo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	@Override
	public String toString() {
		return "Producto [referencia=" + referencia + ", nombre=" + nombre + ", tipo=" + tipo + ", precio=" + precio
				+ ", stock=" + stock + ", stock_minimo=" + stock_minimo + ", descripcion=" + descripcion + "]";
	}
	
	
	

}
