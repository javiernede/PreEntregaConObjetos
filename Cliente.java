package EjerciciosObjetos;

public class Cliente {
	
	//Declaracion de atributos, privados, o sea, se generan dentro de la clase, definen el estado
	// del objeto
	
	private String nombre;
	
	private String email;
	

	public String getNombre() {
		
		return nombre;
	}

	//Getters y Setters,  para acceder a los atributos.
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
	    if (email != null && email.contains("@") && email.indexOf("@") > 0 && email.indexOf("@") < email.length() - 1) {
	        this.email = email;
	    } else {
	        System.out.println(" Email inválido. Debe contener '@' en una posición válida.");
	    }
	}

	
	public Cliente(String nombre,String email )
	{
		this.nombre = nombre;
		
		this.email = email;
	}
	
	
	public void MostrarInformacion()
	{
		System.out.println("El nombre es: "  + this.nombre);
		
		System.out.println("El email es: " + this.email);
	}

	
}
