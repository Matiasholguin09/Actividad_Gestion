import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    private static ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();
    public static HashSet<String> catalogoMaterias = new HashSet<>();
    private static HashMap<String, ArrayList<Double>> registroCalificaciones = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n===========================");
            System.out.println(" 1. Agregar Estudiante");
            System.out.println(" 2. Mostrar Estudiantes");
            System.out.println(" 3. Buscar Estudiante");
            System.out.println(" 4. Eliminar Estudiante");
            System.out.println(" 5. Registrar Materia");
            System.out.println(" 6. Verificar Materia");
            System.out.println(" 7. Contar Materias");
            System.out.println(" 8. Agregar Calificación");
            System.out.println(" 9. Calcular Promedio");
            System.out.println(" 0. Salir");
            System.out.println("Seleccione una opción:");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> agregarEstudiante(scanner);
                case 2 -> mostrarEstudiante();
                case 3 -> buscarEstudiante(scanner);
                case 4 -> eliminarEstudiante(scanner);
                case 5 -> registrarMateria(scanner);
                case 6 -> verificarMaterias(scanner);
                case 7 -> contarMaterias();
                case 8 -> agregarCalificaciones(scanner);
                case 9 -> calcularPromedio(scanner);
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    public static void agregarEstudiante(Scanner sc) {
        System.out.println("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese el ID del estudiante: ");
        String id = sc.nextLine();
        Estudiante estudiante = new Estudiante(nombre, id);
        listaEstudiantes.add(estudiante);
        System.out.println("Estudiante agregado con éxito.");
    }

    public static void mostrarEstudiante() {
        if (listaEstudiantes.isEmpty()) {
            System.out.println("Estudiante no encontrado");
            return;
        }
        System.out.println("\nLISTA DE ESTUDIANTES");
        for (Estudiante e : listaEstudiantes) {
            System.out.println(e);
        }
    }

    public static void buscarEstudiante(Scanner scanner) {
        System.out.println("Buscar por nombre o ID: ");
        String busqueda = scanner.nextLine();
        for (Estudiante e : listaEstudiantes) {
            if (e.getNombre().equalsIgnoreCase(busqueda) || e.getId().equalsIgnoreCase(busqueda)) {
                System.out.println("Encontrado: " + e);
                return;
            }
        }
        System.out.println("Estudiante no encontrado");
    }

    public static void eliminarEstudiante(Scanner scanner) {
        System.out.println("Eliminar por nombre o ID: ");
        String eliminar = scanner.nextLine();
        for (Estudiante e : listaEstudiantes) {
            if (e.getNombre().equalsIgnoreCase(eliminar) || e.getId().equals(eliminar)) {
                listaEstudiantes.remove(e);
                registroCalificaciones.remove(e.getId());
                System.out.println("Estudiante eliminado.");
                return;
            }
        }
        System.out.println("No se encontró un estudiante con ese nombre o ID.");
    }

    public static void registrarMateria(Scanner scanner) {
        System.out.println("Ingrese el nombre de la materia a registrar: ");
        String materia = scanner.nextLine();
        if (catalogoMaterias.add(materia)) {
            System.out.println("Materia registrada con éxito.");
        } else {
            System.out.println("La materia ya está registrada.");
        }
    }

    public static void verificarMaterias(Scanner scanner) {
        System.out.println("Ingrese el nombre de la materia: ");
        String materia = scanner.nextLine();
        if (catalogoMaterias.contains(materia)) {
            System.out.println("La materia está registrada.");
        } else {
            System.out.println("La materia no está registrada.");
        }
    }

    public static void contarMaterias() {
        System.out.println("Total de materias registradas: " + catalogoMaterias.size());
    }

    public static void agregarCalificaciones(Scanner scanner) {
        System.out.println("Ingrese el ID del estudiante: ");
        String idEstudiante = scanner.nextLine();

        boolean existe = false;
        for(Estudiante e : listaEstudiantes) {
            if(e.getId().equals(idEstudiante)) {
                existe = true;
                break;
            }
        }

        if(existe) {
            if (!registroCalificaciones.containsKey(idEstudiante)) {
                registroCalificaciones.put(idEstudiante, new ArrayList<>());
            }
            System.out.println("Ingrese la calificación: ");
            try {
                double calificacion = Double.parseDouble(scanner.nextLine());
                registroCalificaciones.get(idEstudiante).add(calificacion);
                System.out.println("Calificación agregada.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
            }
        } else {
            System.out.println("El estudiante con ese ID no existe.");
        }
    }

    public static void calcularPromedio(Scanner scanner) {
        System.out.println("Ingrese el ID del estudiante: ");
        String idEstudiante = scanner.nextLine();
        ArrayList<Double> calificaciones = registroCalificaciones.get(idEstudiante);
        if (calificaciones != null && !calificaciones.isEmpty()) {
            double suma = 0;
            for (double cal : calificaciones) {
                suma += cal;
            }
            double promedio = suma / calificaciones.size();
            System.out.println("El promedio de " + idEstudiante + ": " + promedio);
        } else {
            System.out.println("No hay calificaciones registradas del ID: " + idEstudiante);
        }
    }
}