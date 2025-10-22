package EjerciciosObjetos;

import javax.swing.JOptionPane;

public class GestorCliente {

    public static Cliente crearCliente() {
        String nombre = leerTexto("Ingrese el nombre del cliente:");
        String email = leerTexto("Ingrese el email del cliente:");
        return new Cliente(nombre, email);
    }

    public static void mostrarCliente(Cliente c) {
        JOptionPane.showMessageDialog(null,
                "👤 Cliente:\n" +
                "Nombre: " + c.getNombre() + "\n" +
                "Email: " + c.getEmail());
    }

    public static void editarCliente(Cliente c) {
        String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", c.getNombre());
        String nuevoEmail = JOptionPane.showInputDialog("Nuevo email:", c.getEmail());

        if (nuevoNombre != null && !nuevoNombre.isBlank()) c.setNombre(nuevoNombre);
        if (nuevoEmail != null && !nuevoEmail.isBlank()) c.setEmail(nuevoEmail);

        JOptionPane.showMessageDialog(null, "✅ Cliente actualizado.");
    }

    private static String leerTexto(String mensaje) {
        String input;
        do {
            input = JOptionPane.showInputDialog(mensaje);
            if (input == null || input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "⚠️ Debe ingresar un valor válido.");
            }
        } while (input == null || input.trim().isEmpty());
        return input.trim();
    }
}
