public class metodoCRUD {
    private objfastfood[][] menu;
    private String[] tiposComida = {"perro", "hamburguesa", "salchpapa", "perra"};
    private String[] tamaños = {"pequeño", "mediano", "grande"};
    
    public metodoCRUD() {
        menu = new objfastfood[4][4]; 
        inicializarMenu();
    }
    
    // CREATE - Crear/Inicializar el menú
    private void inicializarMenu() {
        double[][] precios = {
            {5.0, 7.0, 9.0},       
            {6.0, 8.0, 10.0},      
            {4.0, 6.0, 8.0},       
            {5.5, 7.5, 9.5}        
        };
        
        String[][] descripciones = {
            {"Perro pequeño", "Perro mediano", "Perro grande"},
            {"Hamburguesa pequeña", "Hamburguesa mediana", "Hamburguesa grande"},
            {"Salchpapa pequeña", "Salchpapa mediana", "Salchpapa grande"},
            {"Perra pequeña", "Perra mediana", "Perra grande"}
        };
        
        for (int i = 0; i < tiposComida.length; i++) {
            for (int j = 0; j < tamaños.length; j++) {
                menu[i][j] = new objfastfood(
                    tiposComida[i],
                    tamaños[j],
                    descripciones[i][j],
                    precios[i][j],
                    "Para llevar"
                );
            }
        }
    }
    
    
    public objfastfood obtenerProducto(int tipoComida, int tamaño) {
        if (validarIndices(tipoComida, tamaño)) {
            return menu[tipoComida][tamaño];
        }
        System.out.println("Índices inválidos");
        return null;
    }
    
   
    public void mostrarMenu() {
        System.out.println("\n========== MENÚ COMPLETO ==========");
        for (int i = 0; i < tiposComida.length; i++) {
            System.out.println("\n--- " + tiposComida[i].toUpperCase() + " ---");
            for (int j = 0; j < tamaños.length; j++) {
                objfastfood producto = menu[i][j];
                System.out.println(tamaños[j] + " - $" + producto.getPrecio() + 
                                 " (" + producto.getDescripcion() + ")");
            }
        }
        System.out.println("\n===================================\n");
    }
    
    // UPDATE - Actualizar precio
    public void actualizarPrecio(int tipoComida, int tamaño, double nuevoPrecio) {
        if (validarIndices(tipoComida, tamaño)) {
            menu[tipoComida][tamaño].setPrecio(nuevoPrecio);
            System.out.println("Precio actualizado exitosamente");
        } else {
            System.out.println("Índices inválidos");
        }
    }
    
    // UPDATE - Actualizar descripción
    public void actualizarDescripcion(int tipoComida, int tamaño, String nuevaDescripcion) {
        if (validarIndices(tipoComida, tamaño)) {
            menu[tipoComida][tamaño].setDescripcion(nuevaDescripcion);
            System.out.println("Descripción actualizada exitosamente");
        } else {
            System.out.println("Índices inválidos");
        }
    }
    
    // UPDATE - Actualizar servicio
    public void actualizarServicio(int tipoComida, int tamaño, String nuevoServicio) {
        if (validarIndices(tipoComida, tamaño)) {
            menu[tipoComida][tamaño].setServicio(nuevoServicio);
            System.out.println("Servicio actualizado exitosamente");
        } else {
            System.out.println("Índices inválidos");
        }
    }
    
    // DELETE - Eliminar producto (setear null)
    public void eliminarProducto(int tipoComida, int tamaño) {
        if (validarIndices(tipoComida, tamaño)) {
            menu[tipoComida][tamaño] = null;
            System.out.println("Producto eliminado exitosamente");
        } else {
            System.out.println("Índices inválidos");
        }
    }
    
    // HELPER - Validar índices
    private boolean validarIndices(int tipoComida, int tamaño) {
        return tipoComida >= 0 && tipoComida < tiposComida.length &&
               tamaño >= 0 && tamaño < tamaños.length;
    }
    
    // HELPER - Obtener nombres de tipos de comida
    public String[] getTiposComida() {
        return tiposComida;
    }
    
    // HELPER - Obtener nombres de tamaños
    public String[] getTamaños() {
        return tamaños;
    }
}
