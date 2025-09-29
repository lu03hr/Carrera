package Api;
import Models.*;

import java.util.ArrayList;

public class Main {
    public static void wmain(String[] args) {

        Carrera carrera = new Carrera("Ingeniería de Software");

        // ---------------- PROFESORES ----------------
        Profesor prof1 = new Catedra("P01", "Roberto", "MSc. Sistemas", 10, 20, true);
        Profesor prof2 = new Planta("P02", "Maria", "PhD. Computación", 15, true, TipoContrato.COMPLETO);
        Profesor prof3 = new Planta("P03", "Raul", "Especialista", 8, false, TipoContrato.MEDIO);

        carrera.ingresarProfesor(prof1);
        carrera.ingresarProfesor(prof2);
        carrera.ingresarProfesor(prof3);

        // ---------------- MATERIAS ----------------
        Materia mat1 = new Teorica("M01", "Programación I", 4, 3, (byte)1, prof1);
        Materia mat2 = new Practica("M02", "Laboratorio de Redes", 6, 4, (byte)2, prof2, 3, 2);
        Materia mat3 = new Teorica("M03", "Bases de Datos", 5, 3, (byte)3, prof3);

        carrera.ingresarMateria(mat1);
        carrera.ingresarMateria(mat2);
        carrera.ingresarMateria(mat3);

        // ---------------- ESTUDIANTES ----------------
        ArrayList<Materia> materiasE1 = new ArrayList<>();
        materiasE1.add(mat1);
        materiasE1.add(mat2);

        ArrayList<Materia> materiasE2 = new ArrayList<>();
        materiasE2.add(mat2);
        materiasE2.add(mat3);

        Estudiante est1 = new Pregrado("E01", "Carlos", "12345", 2, materiasE1, true, 4.3);
        Estudiante est2 = new Pregrado("E02", "Ana", "67890", 3, materiasE2, false, 3.8);

        carrera.ingresarEstudiante(est1);
        carrera.ingresarEstudiante(est2);

        // ---------------- PRUEBAS DE MÉTODOS ----------------
        System.out.println("\n--- Pruebas de métodos de Carrera ---");

        // Listar profesores que empiezan con R
        System.out.println("Profesores que empiezan por R: ");
        carrera.obetenerProfesoresR().forEach(p -> System.out.println(" - " + p.getNombre()));

        // Total años experiencia profesores
        System.out.println("Total años de experiencia de todos los profesores: " + carrera.aniosExperienciaP());

        // Número de profesores de cátedra
        System.out.println("Número de profesores de Cátedra: " + carrera.numeroProfesoresCatedra());

        // Materias de un semestre específico
        System.out.println("Materias del semestre 2:");
        carrera.mSemestre(2).forEach(m -> System.out.println(" - " + m.getNombre()));

        // Estudiantes matriculados en una materia
        System.out.println("Estudiantes matriculados en " + mat2.getNombre() + ":");
        carrera.listarestudiantesMateria(mat2).forEach(e -> System.out.println(" - " + e.getNombre()));

        // Horas semanales de una materia
        System.out.println("Horas semanales de " + mat2.getNombre() + ": " + carrera.hSemanalesMateria(mat2));

        // Créditos que cursa un estudiante
        System.out.println("Créditos cursados por " + est1.getNombre() + ": " + carrera.creditosSemestreE(est1));

        System.out.println("\n--- Fin de pruebas ---");
    }
}
