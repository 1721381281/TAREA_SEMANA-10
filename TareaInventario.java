
public class Inventario {
    private List<String> productos; // Lista para almacenar productos
    private static final String ARCHIVO = "inventario.txt"; // Archivo de almacenamiento

    // Constructor: cargar inventario desde archivo al iniciar
    public Inventario() {
        productos = new ArrayList<>();
        cargarInventarioDesdeArchivo(); // Cargar productos al iniciar
    }

    // Añadir producto y actualizar archivo
    public void agregarProducto(String producto) {
        productos.add(producto); // Añade a la lista
        guardarInventarioEnArchivo(); // Actualiza archivo
        System.out.println("Producto añadido correctamente."); // Notificación
    }

    // Eliminar producto y actualizar archivo
    public void eliminarProducto(String producto) {
        if (productos.remove(producto)) {
            guardarInventarioEnArchivo(); // Actualiza archivo
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    // Actualizar producto (reemplazar por uno nuevo)
    public void actualizarProducto(String viejo, String nuevo) {
        int index = productos.indexOf(viejo);
        if (index != -1) {
            productos.set(index, nuevo);
            guardarInventarioEnArchivo(); // Actualiza archivo
            System.out.println("Producto actualizado correctamente.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    // Cargar productos desde archivo al iniciar
    private void cargarInventarioDesdeArchivo() {
        try {
            File archivo = new File(ARCHIVO);
            // Si el archivo no existe, lo crea
            if (!archivo.exists()) {
                archivo.createNewFile();
                System.out.println("Archivo no encontrado. Creado uno nuevo.");
                return;
            }
            // Lee línea por línea y carga en la lista
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                productos.add(linea);
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado. Se creará uno nuevo.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // Guardar lista de productos en el archivo
    private void guardarInventarioEnArchivo() {
        try {
            FileWriter fw = new FileWriter(ARCHIVO);
            BufferedWriter bw = new BufferedWriter(fw);
            // Escribir cada producto en una línea
            for (String producto : productos) {
                bw.write(producto);
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar en archivo: " + e.getMessage());
        }
    }

    // Método para mostrar todos los productos en inventario
    public void mostrarInventario() {
        System.out.println("Inventario actual:");
        for (String producto : productos) {
            System.out.println("- " + producto);
        }
    }

    // Ejemplo de uso
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        inventario.mostrarInventario(); // Mostrar inventario cargado

        // Agregar, eliminar y actualizar productos para probar
        inventario.agregarProducto("Mango");
        inventario.eliminarProducto("Papaya");
        inventario.actualizarProducto("Mango", "Mango amarillo");
        inventario.mostrarInventario(); // Mostrar cambios
    }
}

