package Ejercicio3;

public class Main {
    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println("    SISTEMA ACADEMICO UNIVERSIDAD - EJERCICIO 3            ");
        System.out.println("===============================================================\n");

        Universidad universidad = new Universidad("Universidad Nacional de Buenos Aires");
        System.out.println("Universidad creada: " + universidad.getNombre() + "\n");

        System.out.println(">>> CREANDO PROFESORES Y CURSOS <<<\n");
        
        Profesor prof1 = new Profesor("P001", "Dr. Carlos Rodriguez", "Matematicas");
        Profesor prof2 = new Profesor("P002", "Dra. Ana Maria Lopez", "Programacion");
        Profesor prof3 = new Profesor("P003", "Lic. Roberto Fernandez", "Bases de Datos");

        Curso curso1 = new Curso("C001", "Algebra Lineal");
        Curso curso2 = new Curso("C002", "Programacion I");
        Curso curso3 = new Curso("C003", "Programacion II");
        Curso curso4 = new Curso("C004", "Base de Datos I");
        Curso curso5 = new Curso("C005", "Calculo I");

        System.out.println(">>> AGREGANDO PROFESORES Y CURSOS <<<\n");
        
        universidad.agregarProfesor(prof1);
        universidad.agregarProfesor(prof2);
        universidad.agregarProfesor(prof3);
        
        System.out.println();
        
        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);
        universidad.agregarCurso(curso5);

        System.out.println("\n>>> ASIGNANDO PROFESORES A CURSOS <<<\n");
        
        universidad.asignarProfesorACurso("C001", "P001");
        universidad.asignarProfesorACurso("C005", "P001");
        universidad.asignarProfesorACurso("C002", "P002");
        universidad.asignarProfesorACurso("C003", "P002");
        universidad.asignarProfesorACurso("C004", "P003");

        System.out.println("\n>>> LISTANDO CURSOS <<<");
        universidad.listarCursos();

        System.out.println("\n>>> LISTANDO PROFESORES <<<");
        universidad.listarProfesores();

        System.out.println("\n>>> CURSOS POR PROFESOR <<<");
        prof1.listarCursos();
        prof2.listarCursos();
        prof3.listarCursos();

        System.out.println("\n>>> CAMBIANDO PROFESOR DE UN CURSO <<<\n");
        System.out.println("Reasignando Programacion II\n");
        universidad.asignarProfesorACurso("C003", "P003");

        System.out.println("\nVerificando:");
        prof2.listarCursos();
        prof3.listarCursos();

        System.out.println("\n>>> ELIMINANDO UN CURSO <<<\n");
        universidad.eliminarCurso("C004");

        System.out.println("\nCursos del profesor:");
        prof3.listarCursos();

        System.out.println("\nCursos restantes:");
        universidad.listarCursos();

        System.out.println("\n>>> ELIMINANDO UN PROFESOR <<<\n");
        universidad.eliminarProfesor("P001");

        System.out.println("\nCursos sin profesor:");
        Curso c1 = universidad.buscarCursoPorCodigo("C001");
        Curso c5 = universidad.buscarCursoPorCodigo("C005");
        if (c1 != null) c1.mostrarInfo();
        if (c5 != null) c5.mostrarInfo();

        System.out.println("\n>>> REPORTE FINAL <<<");
        universidad.mostrarReporteCursosPorProfesor();

        System.out.println("\n===============================================================");
        System.out.println("              FIN DEL PROGRAMA                ");
        System.out.println("===============================================================");
    }
}