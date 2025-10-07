package model;

/**
 * Representa un proceso del sistema con prioridad y uso de memoria.
 * Estos procesos son críticos para el funcionamiento del sistema operativo
 * y tienen diferentes niveles de prioridad de ejecución.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class SystemProcess extends Process {
    private int priority;
    private int memoryUsage;

    /**
     * Constructor que crea un proceso de sistema.
     * 
     * @param name nombre del proceso
     * @param priority nivel de prioridad (1-10, siendo 10 la más alta)
     * @param memoryUsage uso de memoria en MB
     */
    public SystemProcess(String name, int priority, int memoryUsage) {
        super(name);
        this.priority = priority;
        this.memoryUsage = memoryUsage;
    }

    /**
     * Ejecuta el proceso de sistema.
     */
    @Override
    public void execute() {
    }

    /**
     * Obtiene la prioridad del proceso.
     * 
     * @return nivel de prioridad (1-10)
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Obtiene el uso de memoria del proceso.
     * 
     * @return memoria utilizada en MB
     */
    public int getMemoryUsage() {
        return memoryUsage;
    }

    /**
     * Representación en cadena del proceso de sistema con su información específica.
     * 
     * @return cadena con información detallada del proceso
     */
    @Override
    public String toString() {
        return super.toString() + 
               " | Prioridad: " + priority + "/10" +
               " | Uso de memoria: " + memoryUsage + " MB";
    }
}