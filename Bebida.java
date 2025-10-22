package EjerciciosObjetos;

public class Bebida extends Producto {
	
	private double volumenEnLitos;
	
	



	public Bebida(String nombre, double precio, int cantidadEnStock,double porcentaje, double volumenEnLitos) {
		
		super(nombre, precio, cantidadEnStock, porcentaje);
		// TODO Auto-generated constructor stub
		
		this.volumenEnLitos = volumenEnLitos;
		
	}
	
	public double getVolumenEnLitos() {
		return volumenEnLitos;
	}

	public void setVolumenEnLitos(double volumenEnLitos) {
		this.volumenEnLitos = volumenEnLitos;
	}
	
	//Metodo propio de bebida
	@Override
	
	public void MostrarProducto()
	{
		super.MostrarProducto(); //Llamo al metodo del padre
		
		System.out.println("Cantidad: " + volumenEnLitos + "en volumen en litros");
	}

}


