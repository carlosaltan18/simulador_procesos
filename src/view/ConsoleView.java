package view;

import model.Process;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

/**
 * Vista de consola para la interacción con el usuario.
 * Maneja toda la entrada y salida del programa.
 * Implementa el componente View del patrón MVC.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class ConsoleView {
    private Scanner scanner;

    /**
     * Constructor que inicializa el scanner para entrada de usuario.
     */
    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal del sistema.
     */
    public void displayMenu() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   SIMULADOR DE SISTEMA OPERATIVO - OS     ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("1. Crear nuevo proceso");
        System.out.println("2. Listar todos los procesos");
        System.out.println("3. Ejecutar proceso específico");
        System.out.println("4. Ejecutar todos los procesos");
        System.out.println("5. Eliminar proceso");
        System.out.println("6. Salir");
        System.out.print("\nSeleccione una opción: ");
    }

    /**
     * Obtiene la elección del usuario del menú principal.
     * Valida que sea un número entero válido.
     * 
     * @return opción seleccionada por el usuario
     */
    public int getUserChoice() {
        int choice = -1;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); 
        } catch (InputMismatchException e) {
            scanner.nextLine(); 
            displayMessage("Error: Debe ingresar un número válido.");
        }
        return choice;
    }

    /**
     * Muestra un mensaje general al usuario.
     * 
     * @param message mensaje a mostrar
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }

    /**
     * Muestra la lista de procesos de forma formateada.
     * 
     * @param processes lista de procesos a mostrar
     */
    public void displayProcesses(ArrayList<Process> processes) {
        if (processes.isEmpty()) {
            System.out.println("\n No hay procesos registrados en el sistema.");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        LISTA DE PROCESOS                               ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════╝");
        System.out.println("Total de procesos: " + processes.size() + "\n");

        for (Process process : processes) {
            System.out.println("├─ " + process.toString());
        }
        System.out.println();
    }

    /**
     * Muestra el submenú para crear un proceso y obtiene los datos necesarios.
     * 
     * @return Map con los datos del proceso a crear
     */
    public Map<String, Object> getProcessCreationData() {
        Map<String, Object> data = new HashMap<>();

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║          CREAR NUEVO PROCESO               ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Seleccione el tipo de proceso:");
        System.out.println("1. Proceso CPU (Cálculo intensivo)");
        System.out.println("2. Proceso I/O (Entrada/Salida)");
        System.out.println("3. Proceso Daemon (Segundo plano)");
        System.out.println("4. Proceso de Red (Network)");
        System.out.println("5. Proceso de Sistema (System)");
        System.out.println("6. Proceso Batch (Por lotes)");
        System.out.println("7. Proceso Interactivo (Interactive)");
        System.out.println("8. Cancelar");
        System.out.print("\nOpción: ");

        int type = getUserChoice();
        data.put("type", type);

        if (type < 1 || type > 7) {
            return data;
        }

        System.out.print("Nombre del proceso: ");
        String name = scanner.nextLine();
        data.put("name", name);

        try {
            switch (type) {
                case 1: 
                    System.out.print("Número de operaciones: ");
                    int operations = scanner.nextInt();
                    System.out.print("Tiempo de ejecución (segundos): ");
                    double execTime = scanner.nextDouble();
                    scanner.nextLine();
                    data.put("operations", operations);
                    data.put("executionTime", execTime);
                    break;

                case 2: 
                    System.out.print("Dispositivo (disco/teclado/red): ");
                    String device = scanner.nextLine();
                    System.out.print("Datos transferidos (KB): ");
                    int dataTransferred = scanner.nextInt();
                    scanner.nextLine();
                    data.put("device", device);
                    data.put("dataTransferred", dataTransferred);
                    break;

                case 3: 
                    System.out.print("Servicio que brinda: ");
                    String service = scanner.nextLine();
                    System.out.print("Frecuencia de ejecución (segundos): ");
                    int frequency = scanner.nextInt();
                    scanner.nextLine();
                    data.put("service", service);
                    data.put("frequency", frequency);
                    break;

                case 4: 
                    System.out.print("Protocolo (TCP/UDP/HTTP): ");
                    String protocol = scanner.nextLine();
                    System.out.print("Puerto: ");
                    int port = scanner.nextInt();
                    System.out.print("Ancho de banda (Mbps): ");
                    int bandwidth = scanner.nextInt();
                    scanner.nextLine();
                    data.put("protocol", protocol);
                    data.put("port", port);
                    data.put("bandwidth", bandwidth);
                    break;

                case 5: 
                    System.out.print("Prioridad (1-10): ");
                    int priority = scanner.nextInt();
                    System.out.print("Uso de memoria (MB): ");
                    int memoryUsage = scanner.nextInt();
                    scanner.nextLine();
                    data.put("priority", priority);
                    data.put("memoryUsage", memoryUsage);
                    break;

                case 6: 
                    System.out.print("Cantidad de tareas: ");
                    int tasksCount = scanner.nextInt();
                    System.out.print("Duración estimada (minutos): ");
                    double estimatedDuration = scanner.nextDouble();
                    scanner.nextLine();
                    data.put("tasksCount", tasksCount);
                    data.put("estimatedDuration", estimatedDuration);
                    break;

                case 7: 
                    System.out.print("Interfaz de usuario (GUI/CLI/Web): ");
                    String userInterface = scanner.nextLine();
                    System.out.print("Tiempo de respuesta (ms): ");
                    int responseTime = scanner.nextInt();
                    scanner.nextLine();
                    data.put("userInterface", userInterface);
                    data.put("responseTime", responseTime);
                    break;
            }
        } catch (InputMismatchException e) {
            scanner.nextLine();
            displayMessage(" Error: Datos inválidos. Proceso no creado.");
            data.put("type", -1);
        }

        return data;
    }

    /**
     * Solicita y obtiene un PID del usuario.
     * 
     * @return PID ingresado por el usuario
     */
    public int getPIDInput() {
        System.out.print("Ingrese el PID del proceso: ");
        int pid = -1;
        try {
            pid = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            displayMessage(" Error: Debe ingresar un número válido.");
        }
        return pid;
    }

    /**
     * Cierra el scanner al finalizar el programa.
     */
    public void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}