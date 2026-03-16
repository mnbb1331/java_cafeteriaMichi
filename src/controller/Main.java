

package controller;
import java.util.Scanner;

import model.*;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		//arreglo categorias
		Categoria[] categorias = new Categoria[3];
		categorias[0] = new Categoria("Bebida", false);
		categorias[1] = new Categoria("Comida rápida", false);
		categorias[2] = new Categoria("Postre", true);

		//arreglo productos:
		Producto[] productos = new Producto[4];
		productos[0]= new Producto("Chicharron", 5500.0, categorias[1]);
		productos[1]= new Producto("Leche asada", 2000.0,  categorias[2]);
		productos[2]= new Producto("Aguita", 1000.0,  categorias[0]);
		productos[3]= new Producto("Cafe", 8000.0,  categorias[0]);
		
		Cafeteria cafe = new Cafeteria();

		
		System.out.println("Bienvenido al sistema de cafeteria");
		System.out.println("**********************************");
		
		int opcion = 0;
		do {
		    System.out.println("1. Registrar Pedido ");	
		    System.out.println("2. Calcular el Valor Total de cada Pedido ");
		    System.out.println("3. Mostrar Total Ventas del Día ");
		    System.out.println("4. Mostrar numero de productos vendidos ");
		    System.out.println("5. Mostar producto mas vendido");
		    System.out.println("0. Salir ");
		    
		    opcion = sc.nextInt();
		    
		    switch (opcion) {
			   case 1:
				   Pedido newPedido = new Pedido();
				   
				   int continuar = 0;
				   
				   System.out.println("***Registrar un nuevo pedido***");
				   do{
					   
					   System.out.println("Estos son los productos disponibles");
					   for (int i = 0; i < productos.length; i++) {
						   System.out.println(i +". Producto: " + productos[i].mostrarNombre() + "/ Precio: "+ productos[i].mostrarPrecio());
					   }
					   
					   System.out.println("Que producto desea? (solo id de producto)");
					   int productoSeleccionado  = sc.nextInt();
					   
					   System.out.println("Selecciono: "+productos[productoSeleccionado].mostrarNombre());
					   System.out.println("Que cantidad desea agregar de este producto? (1-10)");
					   int cantProdSeleccionado = sc.nextInt();
					   
					   ItemPedido item = new ItemPedido(productos[productoSeleccionado], cantProdSeleccionado);
					   
					   newPedido.agregarProducto(item);
					   
					   System.out.println("desea agregar mas productos a este pedido? (1 si / 0 no)");
					   continuar = sc.nextInt();
					   
				   }while(continuar == 1);
				   
				   cafe.registrarPedido(newPedido);
				   break;
				   
			   case 2:
				   cafe.calcularTotalDePedido();
				   break;
				   
			   case 3:
				   System.out.println("El total de ventas del dia es: "+ cafe.calcularAcumuladoVentas());
				   
				   break;
				   
			   case 4:
				   cafe.mostrarNumProductosVendidos();
				   break;
				   
			   case 5:
				   cafe.mostarProductoMasVendido();
				   break;
				   
			   default:
				   System.out.println("opcion no permitida");
				   break;
			   }
			   
		}while(opcion!=0);
	    
	}

}
