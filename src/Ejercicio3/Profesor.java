package Ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String id;
    private String nombre;
    private String especialidad;
    private List<Curso> cursos;

    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void agregarCurso(Curso c) {
        if (c == null) {
            return;
        }
        
        if (!cursos.contains(c)) {
            cursos.add(c);
            if (c.getProfesor() != this) {
                c.setProfesor(this);
            }
        }
    }

    public void eliminarCurso(Curso c) {
        if (c == null) {
            return;
        }
        
        if (cursos.contains(c)) {
            cursos.remove(c);
            if (c.getProfesor() == this) {
                c.setProfesor(null);
            }
        }
    }

    public void listarCursos() {
        System.out.println("\nCursos de " + nombre + ":");
        if (cursos.isEmpty()) {
            System.out.println("  No dicta cursos");
        } else {
            for (Curso curso : cursos) {
                System.out.println("  - [" + curso.getCodigo() + "] " + curso.getNombre());
            }
        }
    }

    public void mostrarInfo() {
        System.out.println("==============================================================");
        System.out.println("  ID: " + id);
        System.out.println("  Nombre: " + nombre);
        System.out.println("  Especialidad: " + especialidad);
        System.out.println("  Cantidad de cursos: " + cursos.size());
        System.out.println("==============================================================");
    }
}