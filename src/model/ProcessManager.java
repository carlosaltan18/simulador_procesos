package model;

import java.util.ArrayList;

/**
 * Gestor de procesos del sistema operativo simulado.
 * Administra la colección de procesos y sus operaciones.
 * Implementa el componente Model del patrón MVC.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class ProcessManager {
    private ArrayList<Process> processes;

    /**
     * Constructor que inicializa el gestor de procesos.
     */
    public ProcessManager() {
        this.processes = new ArrayList<>();
    }

    /**
     * Agrega un nuevo proceso a la lista de procesos.
     * 
     * @param process proceso a agregar
     */
    public void addProcess(Process process) {
        processes.add(process);
    }

    /**
     * Elimina un proceso por su PID.
     * 
     * @param pid identificador del proceso a eliminar
     * @return true si el proceso fue eliminado, false si no se encontró
     */
    public boolean removeProcess(int pid) {
        for (int i = 0; i < processes.size(); i++) {
            if (processes.get(i).getPid() == pid) {
                processes.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Busca y retorna un proceso por su PID.
     * 
     * @param pid identificador del proceso
     * @return el proceso encontrado o null si no existe
     */
    public Process getProcess(int pid) {
        for (Process process : processes) {
            if (process.getPid() == pid) {
                return process;
            }
        }
        return null;
    }

    /**
     * Obtiene la lista completa de procesos.
     * 
     * @return ArrayList con todos los procesos
     */
    public ArrayList<Process> getAllProcesses() {
        return new ArrayList<>(processes);
    }

    /**
     * Ejecuta un proceso específico por su PID.
     * 
     * @param pid identificador del proceso a ejecutar
     */
    public void executeProcess(int pid) {
        Process process = getProcess(pid);
        if (process != null) {
            process.execute();
        }
    }

    /**
     * Ejecuta todos los procesos en la lista.
     */
    public void executeAllProcesses() {
        for (Process process : processes) {
            process.execute();
        }
    }

    /**
     * Verifica si existe un proceso con el PID dado.
     * 
     * @param pid identificador del proceso
     * @return true si el proceso existe, false en caso contrario
     */
    public boolean processExists(int pid) {
        return getProcess(pid) != null;
    }

    /**
     * Obtiene la cantidad total de procesos.
     * 
     * @return número de procesos en el sistema
     */
    public int getProcessCount() {
        return processes.size();
    }
}