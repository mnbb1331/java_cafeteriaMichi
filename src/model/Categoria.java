package model;

public class Categoria {
	
	private String nombre;
	private boolean descuentoPorCategoria;

	public Categoria(String nombre, boolean descuentoPorCategoria) {
		this.nombre = nombre;
		this.descuentoPorCategoria = descuentoPorCategoria;
	}

	public String mostarNombre() {
		return nombre;
	}

	public void cambiarNombre(String nombre) {
		this.nombre = nombre;
	}

	public boolean tieneDescuentoPorCategoria() {
		return descuentoPorCategoria;
	}

	public void cambiarDescuentoPorCategoria(boolean descuentoPorCategoria) {
		this.descuentoPorCategoria = descuentoPorCategoria;
	} 
}
