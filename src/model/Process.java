package model;

/**
 * Clase abstracta que representa un proceso en el sistema operativo.
 * Todos los tipos de procesos heredan de esta clase.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public abstract class Process {
    private int pid;
    private String name;
    private static int nextPID = 1000;

    /**
     * Constructor que inicializa un proceso con un nombre.
     * El PID se asigna automáticamente de forma incremental.
     * 
     * @param name nombre descriptivo del proceso
     */
    public Process(String name) {
        this.pid = nextPID++;
        this.name = name;
    }

    /**
     * Método abstracto que debe ser implementado por cada tipo de proceso.
     * Define el comportamiento específico al ejecutar el proceso.
     */
    public abstract void execute();

    /**
     * Obtiene el PID del proceso.
     * 
     * @return identificador único del proceso
     */
    public int getPid() {
        return pid;
    }

    /**
     * Obtiene el nombre del proceso.
     * 
     * @return nombre del proceso
     */
    public String getName() {
        return name;
    }

    /**
     * Representación en cadena del proceso.
     * 
     * @return cadena con información básica del proceso
     */
    @Override
    public String toString() {
        return "PID: " + pid + " | Nombre: " + name + " | Tipo: " + this.getClass().getSimpleName();
    }

    /**
     * Compara dos procesos por su PID.
     * 
     * @param obj objeto a comparar
     * @return true si los PIDs son iguales, false en caso contrario
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Process process = (Process) obj;
        return pid == process.pid;
    }

    /**
     * Genera un código hash basado en el PID.
     * 
     * @return código hash del proceso
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(pid);
    }
}