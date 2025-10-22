package EjerciciosObjetos;

public class Producto {
	
	private String nombre;

	private double precio;
	
	private int cantidadEnStock;
	
	private double porcentaje;
	
	

	private static int contadorProductos = 0; 
	

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		
		if (this.nombre != null && !nombre.trim().isEmpty())
			
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getCantidadEnStock() {
		
		return this.cantidadEnStock;
	}
	
	public double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(double porcentaje) {
		this.porcentaje = porcentaje;
	}
	
	
	//Aca comienzan los metodos personalizados

	public void setCantidadEnStock(int cantidadEnStock) {
		
		if (cantidadEnStock < 0) {
			
			 System.out.println("No puede ingresar un valor negativo");
			
		}else {
			
			this.cantidadEnStock = cantidadEnStock;
		}
		
	}
	
	// Método para descontar stock
    public void descontarStock(int cantidad) {
    	
        if (cantidad > this.cantidadEnStock) {
        	
            System.out.println("No hay suficiente stock.");
            
        } else {
        	
        	this.cantidadEnStock -= cantidad;
            
            System.out.println("Se descontaron " + cantidad + " unidades. Stock actual: " + this.cantidadEnStock);
        }
    }
    
	// Método para descontar stock
    public void sumarStock(int cantidad) {
    	     	
        	this.cantidadEnStock += cantidad;
            
            System.out.println("Se agregaron " + cantidad + " unidades. Stock actual: " + this.cantidadEnStock);
        }
    
	
	
	 public double calcularImpuesto(double porcentaje) {
		  
	        double impuesto = precio * porcentaje / 100;
	        
	        System.out.println("El impuesto sobre " + nombre + " es: " + impuesto);
	        
	        return impuesto;
	}
	 
	
	public static int getContadorProductos() { 
		return contadorProductos;
	}

	public static void setContadorProductos(int contadorProductos) {
		Producto.contadorProductos = contadorProductos;
	}

	public Producto(String nombre, double precio, int cantidadEnStock, double porcentaje)
	{
		
		this.nombre = nombre;
		
	    this.precio = precio;
	    
	    this.cantidadEnStock = cantidadEnStock; 
	    
	    this.porcentaje = porcentaje;
	    
	    contadorProductos++;
	    
	       
	}
	
	public void MostrarProducto() {
		
		System.out.println("El nombre del producto es: " + this.nombre);
		
		System.out.println("El precio del producto es: " + this.precio);
		
		System.out.println("La cantidad ingresada es : " + this.cantidadEnStock);
		
	}

}
