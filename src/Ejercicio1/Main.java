package Ejercicio1;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        System.out.println("===============================================================");
        System.out.println("        SISTEMA DE GESTION DE STOCK - EJERCICIO 1          ");
        System.out.println("===============================================================\n");

        System.out.println(">>> AGREGANDO PRODUCTOS <<<\n");
        Producto p1 = new Producto("P001", "Arroz Integral 1kg", 1500.00, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Notebook Lenovo", 85000.00, 15, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Camisa Manga Larga", 2500.00, 30, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Juego de Sabanas", 4500.00, 20, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Mouse Inalambrico", 1800.00, 45, CategoriaProducto.ELECTRONICA);

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        System.out.println("\n>>> LISTANDO PRODUCTOS <<<");
        inventario.listarProductos();

        System.out.println("\n>>> BUSCANDO PRODUCTO P002 <<<");
        Producto encontrado = inventario.buscarProductoPorId("P002");
        if (encontrado != null) {
            System.out.println("Producto encontrado:");
            encontrado.mostrarInfo();
        } else {
            System.out.println("Producto no encontrado");
        }

        System.out.println("\n>>> FILTRANDO POR CATEGORIA <<<");
        inventario.filtrarPorCategoria(CategoriaProducto.ELECTRONICA);

        System.out.println("\n>>> ELIMINANDO PRODUCTO P003 <<<");
        inventario.eliminarProducto("P003");
        System.out.println("\nProductos restantes:");
        inventario.listarProductos();

        System.out.println("\n>>> ACTUALIZANDO STOCK <<<");
        inventario.actualizarStock("P001", 75);

        System.out.println("\n>>> TOTAL DE STOCK <<<");
        int totalStock = inventario.obtenerTotalStock();
        System.out.println("Total de unidades: " + totalStock);

        System.out.println("\n>>> PRODUCTO CON MAYOR STOCK <<<");
        Producto mayorStock = inventario.obtenerProductoConMayorStock();
        if (mayorStock != null) {
            System.out.println("Producto con mayor stock:");
            mayorStock.mostrarInfo();
        }

        System.out.println("\n>>> FILTRANDO POR PRECIO <<<");
        inventario.filtrarProductosPorPrecio(1000, 3000);

        System.out.println("\n>>> CATEGORIAS DISPONIBLES <<<");
        inventario.mostrarCategoriasDisponibles();

        System.out.println("\n===============================================================");
        System.out.println("              FIN DEL PROGRAMA                ");
        System.out.println("===============================================================");
    }
}