package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println("       SISTEMA DE GESTION DE BIBLIOTECA - EJERCICIO 2      ");
        System.out.println("===============================================================\n");

        System.out.println(">>> CREANDO BIBLIOTECA <<<\n");
        Biblioteca biblioteca = new Biblioteca("Biblioteca Municipal Jorge Luis Borges");
        System.out.println("Biblioteca: " + biblioteca.getNombre());

        System.out.println("\n>>> CREANDO AUTORES <<<\n");
        Autor autor1 = new Autor("A001", "Gabriel Garcia Marquez", "Colombiano");
        Autor autor2 = new Autor("A002", "J.K. Rowling", "Britanica");
        Autor autor3 = new Autor("A003", "Jorge Luis Borges", "Argentino");
        
        System.out.println("Autores creados:");
        autor1.mostrarInfo();
        autor2.mostrarInfo();
        autor3.mostrarInfo();

        System.out.println("\n>>> AGREGANDO LIBROS <<<\n");
        biblioteca.agregarLibro("978-0307474728", "Cien años de soledad", 1967, autor1);
        biblioteca.agregarLibro("978-0439708180", "Harry Potter y la Piedra Filosofal", 1997, autor2);
        biblioteca.agregarLibro("978-0439064873", "Harry Potter y la Camara Secreta", 1998, autor2);
        biblioteca.agregarLibro("978-9500425964", "Ficciones", 1944, autor3);
        biblioteca.agregarLibro("978-9500426282", "El Aleph", 1949, autor3);

        System.out.println("\n>>> LISTANDO LIBROS <<<");
        biblioteca.listarLibros();

        System.out.println("\n>>> BUSCANDO LIBRO <<<");
        Libro encontrado = biblioteca.buscarLibroPorIsbn("978-0439708180");
        if (encontrado != null) {
            System.out.println("Libro encontrado:");
            encontrado.mostrarInfo();
        } else {
            System.out.println("Libro no encontrado");
        }

        System.out.println("\n>>> FILTRANDO POR ANIO <<<");
        biblioteca.filtrarLibrosPorAnio(1949);

        System.out.println("\n>>> ELIMINANDO LIBRO <<<");
        biblioteca.eliminarLibro("978-0439064873");
        System.out.println("\nLibros restantes:");
        biblioteca.listarLibros();

        System.out.println("\n>>> CANTIDAD DE LIBROS <<<");
        int cantidadTotal = biblioteca.obtenerCantidadLibros();
        System.out.println("Total de libros: " + cantidadTotal);

        System.out.println("\n>>> LISTANDO AUTORES <<<");
        biblioteca.mostrarAutoresDisponibles();

        System.out.println("\n===============================================================");
        System.out.println("              FIN DEL PROGRAMA                ");
        System.out.println("===============================================================");
    }
}