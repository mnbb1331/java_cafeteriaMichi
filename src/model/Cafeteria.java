package model;
import java.util.ArrayList;

public class Cafeteria {
	private boolean promoCafeteria;
	private ArrayList<Pedido> pedidos = new ArrayList<Pedido>();
	
	
	
	public void registrarPedido(Pedido pPedido) {
		pedidos.add(pPedido);
	}
	
	public double calcularAcumuladoVentas() {
		double valorTotalPedidos = 0;
		for (int i = 0; i < pedidos.size(); i++) {
			valorTotalPedidos += pedidos.get(i).mostarTotalPedido();  
		}
		return valorTotalPedidos;
	}
	
	public void calcularTotalDePedido() {
		for (int i = 0; i < pedidos.size(); i++) {
			System.out.println("\n\n*********Pedido #"+ i +"**********");
			System.out.println("Valor Final: "+pedidos.get(i).calcularValorTotalPedido()); 
		}
	}
	
	public int mostrarNumProductosVendidos() {
		int masVendido = 0;
		
		for (int i = 0; i < pedidos.size(); i++) {
			masVendido += pedidos.get(i).cantidadProductos();
		}
		
		return masVendido;
	}
	
	public void mostarProductoMasVendido() {
		System.out.println("aun en desarrollo");
	}
	
}
