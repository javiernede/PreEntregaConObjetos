package EjerciciosObjetos;



import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main(String[] args) {

        // Crear cliente usando el gestor
   /*     Cliente cliente = GestorCliente.crearCliente();*/

        // Crear carrito del cliente
    /*    Carrito carrito = new Carrito(cliente);*/

        // Lista de productos "maestro"
        List<Producto> maestroProductos = new ArrayList<>();

        boolean salir = false; 

        while (!salir) {
            String opcion = JOptionPane.showInputDialog("""
                    === MENÚ PRINCIPAL ===
                   
                    1 - Agregar producto al maestro       
                    2 - Editar producto del maestro
                    3 - Eliminar producto del maestro
                    4 - Ver productos del maestro
                    5 - Salir
                    """);

            if (opcion == null) break;

            switch (opcion) {
          /*    case "1" -> GestorCliente.mostrarCliente(cliente);
                case "2" -> GestorCliente.editarCliente(cliente);*/
                case "1" -> maestroProductos.add(GestorProductos.crearProducto()); /*O sea, acumulo dentro del arrayList el producto o los productos creados en memoria, o sea, es mi base de datos*/
                case "2" -> GestorProductos.editarProducto(maestroProductos);  /*Muestro el listado de productos, y edito mediante el id*/
                case "3" -> GestorProductos.eliminarProducto(maestroProductos);
                case "4" -> GestorProductos.mostrarProductos(maestroProductos, "Maestro");
                case "5" -> salir = true;
                default -> JOptionPane.showMessageDialog(null, "⚠️ Opción no válida.");
            }
        }

        JOptionPane.showMessageDialog(null, "¡Gracias por usar el sistema!");
    }
}
