package EjerciciosObjetos;

import java.util.ArrayList;

public class Pedido {
	
	

	private ArrayList<Producto> productos;
	
	private Cliente cliente;
	

	
	public Pedido (Cliente cliente) {
		
		this.cliente = cliente;
		
		this.productos = new ArrayList<>();
		
	}
	
	public void agregarProducto(Producto p) {
		
		this.productos.add(p);
	}
	
	
	public double CalcularTotal() {
		
		double total = 0;
		
		for (Producto p :productos) {
			
			total += p.getPrecio() * p.getCantidadEnStock();
				
		}
		
		return total;
			
	}
	
}


