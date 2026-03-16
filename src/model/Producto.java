package model;

public class Producto {
	private String nombre;
	private Double precio;
	private Categoria categoria;
	
	
	public Producto(String pNombre, Double pPrecio, Categoria pCategoriaProd) {
		this.nombre = pNombre;
		this.precio= pPrecio;
		this.categoria = pCategoriaProd;
	}
	

	
	public String mostrarNombre() {
		return nombre;
	}
	
	public Double mostrarPrecio() {
		return precio;
	}
	
	public Categoria mostrarCategoria() {
		return categoria;
	}
}
