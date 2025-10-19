package Ejercicio2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        Libro libro = new Libro(isbn, titulo, anioPublicacion, autor);
        libros.add(libro);
        System.out.println("Libro agregado: " + titulo);
    }

    public void listarLibros() {
        System.out.println("\n=================== LIBROS ===================");
        if (libros.isEmpty()) {
            System.out.println("No hay libros");
        } else {
            for (Libro libro : libros) {
                libro.mostrarInfo();
                System.out.println();
            }
        }
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public void eliminarLibro(String isbn) {
        Libro libro = buscarLibroPorIsbn(isbn);
        if (libro != null) {
            libros.remove(libro);
            System.out.println("Libro eliminado: " + libro.getTitulo());
        } else {
            System.out.println("Libro no encontrado");
        }
    }

    public int obtenerCantidadLibros() {
        return libros.size();
    }

    public void filtrarLibrosPorAnio(int anio) {
        System.out.println("\n=================== LIBROS DE " + anio + " ===================");
        boolean encontrado = false;
        for (Libro libro : libros) {
            if (libro.getAnioPublicacion() == anio) {
                libro.mostrarInfo();
                System.out.println();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay libros de ese anio");
        }
    }

    public void mostrarAutoresDisponibles() {
        System.out.println("\n=================== AUTORES ===================");
        if (libros.isEmpty()) {
            System.out.println("No hay libros");
            return;
        }
        
        Set<String> autoresUnicos = new HashSet<>();
        for (Libro libro : libros) {
            autoresUnicos.add(libro.getAutor().getId());
        }
        
        for (Libro libro : libros) {
            if (autoresUnicos.contains(libro.getAutor().getId())) {
                libro.getAutor().mostrarInfo();
                autoresUnicos.remove(libro.getAutor().getId());
            }
        }
    }
}