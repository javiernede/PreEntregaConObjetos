package EjerciciosObjetos;

public class Comida extends Producto {
	
	private String fechaVencimiento;
	
	public Comida(String nombre, double precio, int cantidadEnStock, double porcentaje, String fechaVencimiento) {
		
		super(nombre, precio, cantidadEnStock,porcentaje);
		// TODO Auto-generated constructor stub
		
		this.fechaVencimiento = fechaVencimiento;
	}
	
	
		//Metodo propio de bebida
	
		public void mostrarVolumenEnLitros()
		{
			System.out.println("Fecha: " + this.fechaVencimiento + "en volumen en litros");
		}	
	
}

