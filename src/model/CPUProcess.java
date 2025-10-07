package model;

/**
 * Representa un proceso que realiza tareas intensivas de cálculo.
 * Estos procesos requieren mucha capacidad de CPU para operaciones
 * como compilación, renderizado o procesamiento de gráficos.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class CPUProcess extends Process {
    private int operations;
    private double executionTime;

    /**
     * Constructor que crea un proceso de CPU.
     * 
     * @param name nombre del proceso
     * @param operations número de operaciones a realizar
     * @param executionTime tiempo estimado de ejecución en segundos
     */
    public CPUProcess(String name, int operations, double executionTime) {
        super(name);
        this.operations = operations;
        this.executionTime = executionTime;
    }

    /**
     * Ejecuta el proceso de CPU, simulando tareas de cálculo intensivo.
     */
    @Override
    public void execute() {
    }

    /**
     * Obtiene el número de operaciones del proceso.
     * 
     * @return número de operaciones
     */
    public int getOperations() {
        return operations;
    }

    /**
     * Obtiene el tiempo de ejecución del proceso.
     * 
     * @return tiempo de ejecución en segundos
     */
    public double getExecutionTime() {
        return executionTime;
    }

    /**
     * Representación en cadena del proceso CPU con su información específica.
     * 
     * @return cadena con información detallada del proceso
     */
    @Override
    public String toString() {
        return super.toString() + 
               " | Operaciones: " + operations + 
               " | Tiempo de ejecución: " + executionTime + "s";
    }
}