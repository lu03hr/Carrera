package Models;

import java.util.ArrayList;
import java.util.Optional;
import java.util.*;
import java.util.stream.Collectors;

public record Carrera(String nombre, ArrayList<Estudiante> listaEstudiantes, ArrayList<Materia> listaMaterias, ArrayList<Profesor> listaProfesores) {


    public Carrera(String nombre){
        this(nombre,new ArrayList<>(),new ArrayList<>(),new ArrayList<>());
    }


    public String ingresarEstudiante(Estudiante estudiante){

        if(buscarEstudiante(estudiante.getId()) == null){
            listaEstudiantes.add(estudiante);
            return "El estudiante se registro exitosamente: ";
        }else{
            return "El estudiante ya existe: ";
        }
    }

    public Estudiante buscarEstudiante(String id){
        for(Estudiante e : listaEstudiantes){
            if(e.equals(id)){
                return e;
            }
        }
        return null;
    }

    public String eliminarEstudiante(Estudiante estudiante){
        if(buscarEstudiante(estudiante.getId()) != null){
            listaEstudiantes.remove(estudiante);
            return "El estudiante se ha eliminado exitosamente: ";
        }else{
            return "El estudiante ya existe: ";
        }
    }

    public void actualizarEstudinte (Estudiante estudiante){
        if(buscarEstudiante(estudiante.getId()) != null){
            estudiante.setId(Util.ingresarTexto("Ingrese su nuevo ID: "));
            estudiante.setNombre(Util.ingresarTexto("Ingrese su nuevo Nombre: "));
            estudiante.setDocumento(Util.ingresarTexto("Ingrese su nuevo Documento: "));
            estudiante.setSemestre(Util.ingresarEntero("Ingrese su nuevo semestre: "));
            estudiante.setId(Util.ingresarTexto("Ingrese su nuevo ID: "));
        }
    }

    public String ingresarMateria(Materia materia){
        if(buscarMateria(materia.getCodigo()).isEmpty()){
            listaMaterias.add(materia);
            return "El Materia se registro exitosamente: ";
        }else{
            return "El Materia ya existe: ";
        }
    }

    public Optional<Materia> buscarMateria(String id){
        return listaMaterias.stream().filter(x -> x.getCodigo().equals(id)).findFirst();
    }

    public String eliminarMateria(Materia materia){
        if(buscarMateria(materia.getCodigo()).isPresent()){
            listaMaterias.remove(materia);
            return "El Materia se ha eliminado exitosamente: ";
        }else{
            return "El Materia ya existe: ";
        }
    }

    public void actualizarMateria (Materia materia){
        if(buscarMateria(materia.getCodigo()).isPresent()){
            materia.setCodigo(Util.ingresarTexto("Ingrese su nuevo Codigo: "));
            materia.setNombre(Util.ingresarTexto("Ingrese su nuevo Nombre: "));
            materia.setHoraSemana(Util.ingresarEntero("Ingrese su nuevo horaSemana: "));
            materia.setCreditos(Util.ingresarEntero("Ingrese su nuevo creditos: "));
            materia.setSemestres(Util.ingresarByte("Ingrese su nuevo semestres: "));
        }
    }

    public String ingresarProfesor(Profesor profesor){
        if(buscarProfesor(profesor.getId()).isEmpty()){
            listaProfesores.add(profesor);
            return "El profesor se registro exitosamente: ";
        }else{
            return "El profesor ya existe: ";
        }
    }

    public Optional<Profesor> buscarProfesor(String id){
        return listaProfesores.stream().filter(x -> x.getId().equals(id)).findFirst();
    }


    public String eliminarProfesor(Profesor profesor){
        if(buscarProfesor(profesor.getId()).isPresent()){
            listaProfesores.remove(profesor);
            return "El Profesor se ha eliminado exitosamente: ";
        }else{
            return "El Profesor ya existe: ";
        }
    }

    public void actualizarProfesor (Profesor profesor){
        if(buscarProfesor(profesor.getId()).isPresent()){
            profesor.setId(Util.ingresarTexto("Ingrese su nuevo ID: "));
            profesor.setNombre(Util.ingresarTexto("Ingrese su nuevo Nombre: "));
            profesor.setTitulo(Util.ingresarTexto("Ingrese su nuevo Titulo: "));
            profesor.setAniosExperencia(Util.ingresarEntero("Ingrese su nuevo AnioExperencia: "));
        }
    }


    /**
     *
     *  Este metodo asigna las materias a un profesor, las materias deben estar registradas anteriormente
     * @param idProfesor
     * @param listaMaterias
     * @return
     */
    public String registrarMateriasP(String idProfesor, ArrayList<Materia> listaMaterias) {
        ArrayList<Materia> listaMateriasN = new ArrayList<>();
        String mensaje = "";
        Optional<Profesor> profesorEncontrado = buscarProfesor(idProfesor);

        if (!profesorEncontrado.isPresent()) return "Profesor no existe";

        Profesor profesor = profesorEncontrado.get();
        profesor.getListaMaterias().addAll(listaMaterias);

        return "Las materias han sido asignadas exitosamente";

    }
    public String registrarMateriasE(String id){
        ArrayList<Materia> listaMateriasN = new ArrayList<>();
        String mensaje = "";
        for(Estudiante p : listaEstudiantes){
            if(p.getId().equals(id)){
                int cantidadVeces = Util.ingresarEntero("Ingrese la cantidad de materias: ");
                while(cantidadVeces > 0){
                    String nombreMateria = Util.ingresarTexto("Ingresar nombre Materia: ");
                    for(Materia m : listaMaterias){
                        if(m.getNombre().equals(nombreMateria)){
                            listaMateriasN.add(m);
                            mensaje =  "La materia seha registrado con exito: ";
                        }
                        else{
                            mensaje =  "La materia no existe: ";
                        }
                    }
                    cantidadVeces--;
                }
                p.setListaMaterias(listaMateriasN);
            }
        }
        return mensaje;

    }

    public String registrarEstudianteM(String codigo){
        ArrayList<Estudiante> listaEstudianteN = new ArrayList<>();
        String mensaje = "";
        for(Materia p : listaMaterias){
            if(p.getCodigo().equals(codigo)){
                int cantidadVeces = Util.ingresarEntero("Ingrese la cantidad de estudiantes: ");
                while(cantidadVeces > 0){
                    String nombreEstudiante = Util.ingresarTexto("Ingresar nombre estudiante: ");
                    for(Estudiante m : listaEstudiantes){
                        if(m.getNombre().equals(nombreEstudiante)){
                            listaEstudianteN.add(m);
                            mensaje =  "El estudiante se ha registrado con exito: ";
                        }
                        else{
                            mensaje =  "El estudiante no existe: ";
                        }
                    }
                    cantidadVeces--;
                }
                p.setListaEstudiantes(listaEstudianteN);
            }
        }
        return mensaje;

    }


    public String registrarProfesorM(String codigo){
        String mensaje = "";
        for(Materia p : listaMaterias){
            if(p.getCodigo().equals(codigo)){
                String nombreProfesor = Util.ingresarTexto("Ingresar nombre estudiante: ");
                for(Profesor m : listaProfesores){
                    if(m.getNombre().equals(nombreProfesor)){
                        p.setProfesor(m);
                        mensaje =  "El profesor se ha registrado con exito: ";
                    }
                    else{
                        mensaje =  "El profesor no existe: ";
                    }
                }
            }
        }
        return mensaje;
    }


    //obtener la lista de pofesores que empiecen por R

    public List<Profesor> obetenerProfesoresR(){
        char letra = 'r';
        return listaProfesores.stream().filter(x -> x.getNombre().toLowerCase().charAt(0) == letra).collect(Collectors.toList());
    }


    //sumar todos los anios de experencia de todos los profesores

    public int aniosExperienciaP (){
        return (int) listaProfesores.stream().mapToInt(Profesor::getAniosExperencia).sum();
    }


    //saber cuantos profesores son de Catedra

    public int numeroProfesoresCatedra() {
        return (int) listaProfesores.stream().filter(x -> x instanceof Catedra).count();
    }

    //consultar todas las materias de un semestre específico

    public List<Materia> mSemestre (int semestre){
        return listaMaterias.stream().filter(x -> x.getSemestres()== semestre).collect(Collectors.toList());
    }

    //listar los estudiantes matriculados en una asignatura determinada

    public List<Estudiante> listarestudiantesMateria(Materia materia){
        return listaEstudiantes.stream().filter(x -> x.getListaMaterias().contains(materia)).collect(Collectors.toList());
    }

    //calcular el total de horas semanales de una materia (sumando teoría y práctica)

    public int hSemanalesMateria(Materia materia){
        return (int) listaMaterias.stream().filter(m -> m.equals(materia)).mapToInt(Materia::getHoraSemana).sum();
    }

    //obtener el número total de créditos que un estudiante cursa en el semestre

    public int creditosSemestreE (Estudiante estudiante){
        return listaEstudiantes.stream().filter(x -> x.getId().equals(estudiante.getId())).flatMap(x -> x.getListaMaterias().stream()).mapToInt(Materia::getCreditos).sum();
    }

    //filter, map, count or sum, reduce, anyMatch
}










