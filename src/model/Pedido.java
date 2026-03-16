package model;

import java.util.ArrayList;

public class Pedido {
	private ArrayList<ItemPedido> items = new ArrayList<ItemPedido>();
	private double valorFinal;
	
	//constantes
	private final int CANTIDAD_PARA_APLICAR_DESCUENTO = 3;
	private final double DESCUENTO_CANTIDAD =  0.1;
	
	private final double VALOR_PARA_APLICAR_DESCUENTO = 10000;
	private final double DESCUENTO_VALOR =  0.2;

	
	//metodos publicos
	public void agregarProducto(ItemPedido pItem) {
		items.add(pItem);
	}
	
	public int cantidadProductos() {
		int cantidad = 0;
		
		for (int i = 0; i < items.size(); i++) {
			cantidad += items.get(i).getCantidad();
		}
		
		return cantidad;
	}
	
	public double calcularValorTotalPedido() {
		double valorBruto = 0;
		double valorProductos = 0;
		//recorrer y sacar descuento por cantidad
		for (int i = 0; i < items.size(); i++) {
			valorBruto += items.get(i).valorPedido(); 
			valorProductos += items.get(i).calcularSubtotal(DESCUENTO_CANTIDAD, CANTIDAD_PARA_APLICAR_DESCUENTO);
		}
		
		System.out.println("Valor bruto productos: " + valorBruto);
		System.out.println("Valor con descuento cantidad: "+ valorProductos);
		
		// verificar descuento por monto o valor
		if(valorProductos >= VALOR_PARA_APLICAR_DESCUENTO) {
			valorProductos = valorProductos * (1 - DESCUENTO_VALOR);
		}
		System.out.println("Valor con descuento por monto total:" + valorProductos);
		
		valorFinal = valorProductos;
		return valorProductos;
	}
	
	public double mostarTotalPedido() {
		return valorFinal;
	}
	
}
