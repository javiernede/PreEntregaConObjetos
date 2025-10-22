====================================================
SISTEMA DE GESTIÓN DE PRODUCTOS - CRUD CON ARRAYLIST
====================================================

📌 Proyecto: EjerciciosObjetos / CrudProductosConArrayList  
📦 Paquete principal: EjerciciosObjetos  
📂 Archivos principales:
   - main.java
   - GestorProductos.java
   - Producto.java
   - Bebida.java

----------------------------------------------------
🧩 DESCRIPCIÓN GENERAL 
----------------------------------------------------
Este proyecto implementa una pequeña aplicación de escritorio en Java
para la gestión de productos, utilizando ventanas gráficas (`JOptionPane`).

El sistema permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
sobre una lista de productos almacenados en memoria mediante un `ArrayList`.

Es un ejercicio orientado a objetos que aplica conceptos de:
- Clases y objetos
- Herencia (Producto y Bebida)
- Listas genéricas (`List<Producto>`)
- Validación de datos mediante diálogos
- Reutilización de código en un gestor

----------------------------------------------------
🏗️ ESTRUCTURA DEL PROGRAMA
----------------------------------------------------

🔹 Clase `main`
----------------
Contiene el menú principal de la aplicación.
Permite al usuario seleccionar opciones y delega la lógica
en los métodos de la clase `GestorProductos`.

**Opciones disponibles:**
1. Agregar producto al maestro  
2. Editar producto existente  
3. Eliminar producto del maestro  
4. Ver productos del maestro  
5. Salir del programa

Los productos se almacenan en una lista `List<Producto>` llamada `maestroProductos`,
que actúa como base de datos en memoria.

---

🔹 Clase `GestorProductos`
--------------------------
Encargada de manejar toda la lógica relacionada con los productos.
Contiene métodos estáticos para:

1. **crearProducto()**
   - Pide los datos del producto (nombre, precio, stock, porcentaje).
   - Pregunta si el producto es una bebida.
   - Si lo es, pide además el volumen en litros.
   - Devuelve un objeto `Producto` o `Bebida`.

2. **mostrarProductos(List<Producto> lista, String titulo)**
   - Muestra todos los productos de la lista en un formato legible.
   - Indica índice, nombre, precio, stock y volumen (si aplica).

3. **editarProducto(List<Producto> lista)**
   - Permite modificar los datos de un producto existente.
   - Se selecciona por índice (mostrado previamente).
   - Actualiza todos los campos (nombre, precio, stock, porcentaje, volumen).

4. **eliminarProducto(List<Producto> lista)**
   - Muestra la lista de productos y permite eliminar uno por su índice.
   - Confirma la eliminación mostrando el nombre del producto eliminado.

5. **pedirIndiceValido(List<Producto> lista, String mensaje)**
   - Método auxiliar que valida que el usuario ingrese un número de índice válido.

---

🔹 Clase `Producto`
-------------------
Representa un producto genérico.
Contiene atributos como:
- `nombre`
- `precio`
- `cantidadEnStock`
- `porcentaje`

Incluye constructores, getters y setters.

---

🔹 Clase `Bebida`
-----------------
Extiende de `Producto` y agrega el campo:
- `volumenEnLitros`

Permite distinguir productos líquidos dentro del sistema.

---

----------------------------------------------------
🧠 FUNCIONAMIENTO DEL PROGRAMA
----------------------------------------------------
1. Al ejecutar el programa, aparece un menú principal.
2. El usuario puede crear, editar, eliminar o visualizar productos.
3. Todos los datos se manejan en memoria (sin base de datos externa).
4. El flujo de interacción se realiza con ventanas eme
