package model;

/**
 * Representa un proceso interactivo que requiere respuesta del usuario.
 * Estos procesos tienen interfaces gráficas o de línea de comandos
 * y esperan entrada continua del usuario durante su ejecución.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class InteractiveProcess extends Process {
    private String userInterface;
    private int responseTime;

    /**
     * Constructor que crea un proceso interactivo.
     * 
     * @param name nombre del proceso
     * @param userInterface tipo de interfaz de usuario (ej: GUI, CLI, Web)
     * @param responseTime tiempo de respuesta esperado en milisegundos
     */
    public InteractiveProcess(String name, String userInterface, int responseTime) {
        super(name);
        this.userInterface = userInterface;
        this.responseTime = responseTime;
    }

    /**
     * Ejecuta el proceso interactivo.
     */
    @Override
    public void execute() {
    }

    /**
     * Obtiene el tipo de interfaz de usuario.
     * 
     * @return tipo de interfaz
     */
    public String getUserInterface() {
        return userInterface;
    }

    /**
     * Obtiene el tiempo de respuesta del proceso.
     * 
     * @return tiempo de respuesta en milisegundos
     */
    public int getResponseTime() {
        return responseTime;
    }

    /**
     * Representación en cadena del proceso interactivo con su información específica.
     * 
     * @return cadena con información detallada del proceso
     */
    @Override
    public String toString() {
        return super.toString() + 
               " | Interfaz: " + userInterface + 
               " | Tiempo de respuesta: " + responseTime + " ms";
    }
}