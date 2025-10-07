package model;

/**
 * Representa un proceso por lotes que ejecuta múltiples tareas secuencialmente.
 * Estos procesos procesan grandes volúmenes de datos sin interacción del usuario,
 * típicamente durante períodos de baja actividad del sistema.
 * 
    @author Carlos Altán
 * @since 2025-10-6
 */
public class BatchProcess extends Process {
    private int tasksCount;
    private double estimatedDuration;

    /**
     * Constructor que crea un proceso batch.
     * 
     * @param name nombre del proceso
     * @param tasksCount cantidad de tareas a ejecutar
     * @param estimatedDuration duración estimada total en minutos
     */
    public BatchProcess(String name, int tasksCount, double estimatedDuration) {
        super(name);
        this.tasksCount = tasksCount;
        this.estimatedDuration = estimatedDuration;
    }

    /**
     * Ejecuta el proceso batch, procesando las tareas secuencialmente.
     */
    @Override
    public void execute() {
    }

    /**
     * Obtiene la cantidad de tareas del proceso.
     * 
     * @return número de tareas
     */
    public int getTasksCount() {
        return tasksCount;
    }

    /**
     * Obtiene la duración estimada del proceso.
     * 
     * @return duración estimada en minutos
     */
    public double getEstimatedDuration() {
        return estimatedDuration;
    }

    /**
     * Representación en cadena del proceso batch con su información específica.
     * 
     * @return cadena con información detallada del proceso
     */
    @Override
    public String toString() {
        return super.toString() + 
               " | Tareas: " + tasksCount + 
               " | Duración estimada: " + estimatedDuration + " minutos";
    }
}