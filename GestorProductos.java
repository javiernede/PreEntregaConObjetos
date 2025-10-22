package EjerciciosObjetos;


import java.util.List;
import javax.swing.JOptionPane;

public class GestorProductos {
	
    // -------------------------------
    // CREAR PRODUCTO
    // -------------------------------
    public static Producto crearProducto() {
        String nombre = JOptionPane.showInputDialog("Nombre del producto:");
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
        int stock = Integer.parseInt(JOptionPane.showInputDialog("Stock:"));
        double porcentaje = Double.parseDouble(JOptionPane.showInputDialog("Porcentaje:"));

        int esBebida = JOptionPane.showConfirmDialog(
            null, 
            "¿Es una bebida?", 
            "Tipo de producto",
            JOptionPane.YES_NO_OPTION
        );

        if (esBebida == JOptionPane.YES_OPTION) {
        	
            double volumen = Double.parseDouble(JOptionPane.showInputDialog("Volumen en litros:"));
            
            return new Bebida(nombre, precio, stock, porcentaje, volumen); /*Devuelve un objeto bebuda   nueva bebida*/
            
        } else {
        	
        	JOptionPane.showMessageDialog(null, "Producto Registrado " );
        	
            return new Producto(nombre, precio, stock, porcentaje); /*Devuelve un nuevo producto*/
        }
    }

    // -------------------------------
    // MOSTRAR PRODUCTOS
    // -------------------------------
    public static void mostrarProductos(List<Producto> lista, String titulo) {
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos registrados en " + titulo);
            return;
        }

        StringBuilder sb = new StringBuilder("Productos disponibles:\n");

        for (int i = 0; i < lista.size(); i++) { /*Recorro la lista de productos*/
            Producto p = lista.get(i);
            sb.append(i).append(" - ").append(p.getNombre())
              .append(" | Precio: $").append(p.getPrecio())
              .append(" | Stock: ").append(p.getCantidadEnStock());

            if (p instanceof Bebida) {
                Bebida b = (Bebida) p;
                sb.append(" | Volumen: ").append(b.getVolumenEnLitos()).append(" L");
            }
            sb.append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // -------------------------------
    // PEDIR ÍNDICE VÁLIDO
    // -------------------------------
    public static int pedirIndiceValido(List<Producto> lista, String mensaje) {
        int indice = -1;
        while (indice < 0 || indice >= lista.size()) {
            try {
                indice = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un número válido.");
            }
        }
        return indice;
    }

    // -------------------------------
    // EDITAR PRODUCTO
    // -------------------------------
    public static void editarProducto(List<Producto> lista) {
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para editar.");
            return;
        }

        mostrarProductos(lista, "Maestro");
        int indice = pedirIndiceValido(lista, "Ingrese el número del producto a editar:"); /*Solicito que ingrese un indice previamente mostrado por pantalla*/
        Producto p = lista.get(indice);

        String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", p.getNombre());
        double nuevoPrecio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:", p.getPrecio()));
        int nuevoStock = Integer.parseInt(JOptionPane.showInputDialog("Nuevo stock:", p.getCantidadEnStock()));
        double nuevoPorcentaje = Double.parseDouble(JOptionPane.showInputDialog("Nuevo porcentaje:", p.getPorcentaje()));

        p.setNombre(nuevoNombre); /*Llamo al metodo de clase, para setear el nombre del producto*/
        p.setPrecio(nuevoPrecio);
        p.setCantidadEnStock(nuevoStock);
        p.setPorcentaje(nuevoPorcentaje); 

        if (p instanceof Bebida) {
            Bebida b = (Bebida) p;
            double nuevoVolumen = Double.parseDouble(JOptionPane.showInputDialog("Nuevo volumen (L):", b.getVolumenEnLitos()));
            b.setVolumenEnLitos(nuevoVolumen);
        }

        JOptionPane.showMessageDialog(null, "Producto actualizado correctamente.");
    }

    // -------------------------------
    // ELIMINAR PRODUCTO
    // -------------------------------
    public static void eliminarProducto(List<Producto> lista) {
        if (lista.isEmpty()) { /*Si la lista esta vacia*/
            JOptionPane.showMessageDialog(null, "No hay productos para eliminar.");
            return;
        }

        mostrarProductos(lista, "Maestro"); /*Siempre muestro el listado de productos primero, antes de informar al usuario que producto eliminar*/
        int indice = pedirIndiceValido(lista, "Ingrese el número del producto a eliminar:");
        Producto eliminado = lista.remove(indice);
        JOptionPane.showMessageDialog(null, "Producto '" + eliminado.getNombre() + "' eliminado correctamente.");
    }
}
