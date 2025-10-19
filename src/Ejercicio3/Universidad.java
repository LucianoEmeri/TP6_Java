package Ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarProfesor(Profesor p) {
        if (p != null && !profesores.contains(p)) {
            profesores.add(p);
            System.out.println("Profesor agregado: " + p.getNombre());
        }
    }

    public void agregarCurso(Curso c) {
        if (c != null && !cursos.contains(c)) {
            cursos.add(c);
            System.out.println("Curso agregado: " + c.getNombre());
        }
    }

    public void asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profesor = buscarProfesorPorId(idProfesor);

        if (curso == null) {
            System.out.println("Curso no encontrado");
            return;
        }

        if (profesor == null) {
            System.out.println("Profesor no encontrado");
            return;
        }

        curso.setProfesor(profesor);
        System.out.println("Asignado: " + profesor.getNombre() + " -> " + curso.getNombre());
    }

    public void listarProfesores() {
        System.out.println("\n=================== PROFESORES ===================");
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores");
        } else {
            for (Profesor p : profesores) {
                p.mostrarInfo();
                System.out.println();
            }
        }
    }

    public void listarCursos() {
        System.out.println("\n=================== CURSOS ===================");
        if (cursos.isEmpty()) {
            System.out.println("No hay cursos");
        } else {
            for (Curso c : cursos) {
                c.mostrarInfo();
                System.out.println();
            }
        }
    }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public void eliminarCurso(String codigo) {
        Curso curso = buscarCursoPorCodigo(codigo);
        if (curso != null) {
            if (curso.getProfesor() != null) {
                curso.getProfesor().eliminarCurso(curso);
            }
            cursos.remove(curso);
            System.out.println("Curso eliminado: " + curso.getNombre());
        } else {
            System.out.println("Curso no encontrado");
        }
    }

    public void eliminarProfesor(String id) {
        Profesor profesor = buscarProfesorPorId(id);
        if (profesor != null) {
            List<Curso> cursosDelProfesor = new ArrayList<>(profesor.getCursos());
            for (Curso curso : cursosDelProfesor) {
                curso.setProfesor(null);
            }
            profesores.remove(profesor);
            System.out.println("Profesor eliminado: " + profesor.getNombre());
        } else {
            System.out.println("Profesor no encontrado");
        }
    }

    public void mostrarReporteCursosPorProfesor() {
        System.out.println("\n=================== REPORTE ===================");
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores");
            return;
        }

        for (Profesor p : profesores) {
            System.out.println("\nProfesor: " + p.getNombre());
            System.out.println("Cursos: " + p.getCursos().size());
            if (!p.getCursos().isEmpty()) {
                for (Curso c : p.getCursos()) {
                    System.out.println("  - [" + c.getCodigo() + "] " + c.getNombre());
                }
            }
        }
    }
}