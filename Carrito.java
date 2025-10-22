package EjerciciosObjetos;

import java.util.ArrayList;
import java.util.List;

import EjerciciosObjetos.ItemCarrito;



public class Carrito {
	
	private ArrayList<Producto> productos;
	
	private ArrayList<Integer> cantidades; 
	
	private ArrayList<ItemCarrito> items;
	
	private Cliente cliente;
	

	public double CalcularTotal() {
			
		double total = 0;
		
		for (int i = 0; i < productos.size(); i++) {
			
		    Producto p = productos.get(i);
		    
		    int cant = cantidades.get(i);
		    
		    total += p.getPrecio() * cant;
		}
			
			 System.out.println("-------------------------");
			 
			 System.out.println("El total de la compra es: " + total);
			
			 return total;
				
		}
	
	public void agregarProducto(Producto p, int cantidad) {
		
	    items.add(new ItemCarrito(p, cantidad));
	    
	}
	
	
	 public ArrayList<Producto> getProductos() {
		 
	        return productos;
	    }
	
	public void MostrarProductoCarrito() {
		
		System.out.println("-------------------------");
			
		System.out.println("Carrito de: " + cliente.getNombre());

	    for (int i = 0; i < productos.size(); i++) {
	    	
	        Producto p = productos.get(i);
	        
	        int cant = cantidades.get(i); // cantidad comprada de ese producto

	        System.out.println("-------------------------");
	        
	        System.out.println("Producto: " + p.getNombre());
	        
	        System.out.println("Precio: " + p.getPrecio());
	        
	        System.out.println("Cantidad: " + cant);
	        
	        System.out.println("Subtotal: " + (p.getPrecio() * cant));
	    }
	    
	}
	



	public Carrito (Cliente cliente) {
		
		this.cliente = cliente;
		
		this.productos = new ArrayList<>();
		
		this.cantidades = new ArrayList<>();
		
	}

}
