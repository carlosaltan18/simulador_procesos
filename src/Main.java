import controller.ProcessController;

/**
 * Clase principal del simulador de sistema operativo.
 * Punto de entrada del programa.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class Main {
    /**
     * Método principal que inicia la aplicación.
     * 
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        ProcessController controller = new ProcessController();
        controller.run();
        System.out.println("\n¡Gracias por usar el Simulador de Procesos!");
    }
}