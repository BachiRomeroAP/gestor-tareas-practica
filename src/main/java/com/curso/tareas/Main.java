package com.curso.tareas;
import com.curso.tareas.model.Tarea;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Gestor de tareas en consola: punto de partida de la charla 1.
 * Seguí EJERCICIOS.md: cada ejercicio le agrega una parte a este programa.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<Long, Tarea> tareas = new HashMap<>();
    private static long siguienteId = 1;

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();

            opcion = leerEntero("Elegí una opción: ");

            switch (opcion) {
                case 1:
                    agregarTarea();
                    break;
                case 2:
                    listarTareas();
                    break;
                case 3:
                    completarTarea();
                    break;
                case 4:
                    eliminarTarea();
                    break;
                case 5:
                    buscarTarea();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=== Gestor de tareas ===");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Completar tarea");
        System.out.println("4. Eliminar tarea");
        System.out.println("5. Buscar tarea");
        System.out.println("0. Salir");
    }

    private static void agregarTarea() {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        if (titulo.isEmpty()) {
            System.out.println("El título no puede estar vacío");
            return;
        }

        Tarea tarea = new Tarea(siguienteId, titulo);
        tareas.put(siguienteId, tarea);
        siguienteId++;

        System.out.println("Tarea agregada");
    }

    private static void completarTarea() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas para completar");
            return;
        }

        long id = leerEntero("Ingresá el ID de la tarea que querés completar: ");

        Tarea tarea = tareas.get(id);

        if (tarea == null) {
            System.out.println("No existe una tarea con ese ID");
            return;
        }

        tarea.completar();
        System.out.println("Tarea completada correctamente");
    }

    private static void eliminarTarea() {
        long id = leerEntero("Ingresá el ID de la tarea que querés eliminar: ");
        Tarea tarea = tareas.get(id);

        if (tarea == null) {
            System.out.println("No existe una tarea con ese ID");
            return;
        }

        tareas.remove(id);
        System.out.println("Tarea eliminada correctamente");
    }

    private static void buscarTarea() {
        String texto = leerTexto("Texto a buscar: ").toLowerCase();

        List<Tarea> encontradas = new ArrayList<>();

        for (Tarea tarea : tareas.values()) {
            if (tarea.getTitulo().toLowerCase().contains(texto)) {
                encontradas.add(tarea);
            }
        }

        if (encontradas.isEmpty()) {
            System.out.println("No se encontraron tareas");
            return;
        }

        System.out.println("Tareas encontradas:");
        for (Tarea tarea : encontradas) {
            System.out.println(tarea);
        }
    }

    private static void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas");
            return;
        }

        List<Tarea> lista = new ArrayList<>(tareas.values());

        lista.sort((a, b) -> a.getId().compareTo(b.getId()));

        for (Tarea tarea : lista) {
            System.out.println(tarea);
        }
    }

    // ------------------------------------------------------------------
    // Métodos de ayuda para leer de la consola: ya están listos, usalos.
    // ------------------------------------------------------------------

    /** Lee un número; si el usuario escribe otra cosa, lo vuelve a pedir. */
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Ingresá un número: ");
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // descarta el Enter que deja nextInt()
        return valor;
    }

    /** Lee una línea de texto, sin espacios al principio ni al final. */
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
}
