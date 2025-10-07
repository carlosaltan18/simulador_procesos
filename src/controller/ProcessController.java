package controller;

import model.*;
import view.ConsoleView;
import java.util.Map;
import model.Process;

/**
 * Controlador que coordina las operaciones entre el modelo y la vista.
 * Implementa el componente Controller del patrón MVC.
 * Gestiona el flujo de ejecución del programa.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class ProcessController {
    private ProcessManager model;
    private ConsoleView view;
    private boolean running;

    /**
     * Constructor que inicializa el modelo, la vista y el estado de ejecución.
     * 
     */
    public ProcessController() {
        this.model = new ProcessManager();
        this.view = new ConsoleView();
        this.running = true;
    }

    /**
     * Inicia el bucle principal del programa, mostrando el menú y manejando las opciones del usuario.
     * 
     */
    public void run() {
        view.displayMessage("\nBienvenido al Simulador de Sistema Operativo");
        
        while (running) {
            view.displayMenu();
            int choice = view.getUserChoice();

            switch (choice) {
                case 1:
                    handleCreateProcess();
                    break;
                case 2:
                    handleListProcesses();
                    break;
                case 3:
                    handleExecuteProcess();
                    break;
                case 4:
                    handleExecuteAll();
                    break;
                case 5:
                    handleDeleteProcess();
                    break;
                case 6:
                    handleExit();
                    break;
                default:
                    view.displayMessage("Opción inválida. Por favor seleccione una opción del 1 al 6.");
            }
        }

        view.closeScanner();
    }

   /**
    * Maneja la creación de un nuevo proceso.
    * además, valida el tipo de proceso seleccionado.
    */
    private void handleCreateProcess() {
        Map<String, Object> data = view.getProcessCreationData();
        int type = (int) data.get("type");

        if (type < 1 || type > 7) {
            view.displayMessage(" Creación de proceso cancelada.");
            return;
        }

        String name = (String) data.get("name");
        Process newProcess = null;

        try {
            switch (type) {
                case 1: 
                    newProcess = new CPUProcess(
                        name,
                        (int) data.get("operations"),
                        (double) data.get("executionTime")
                    );
                    break;

                case 2: 
                    newProcess = new IOProcess(
                        name,
                        (String) data.get("device"),
                        (int) data.get("dataTransferred")
                    );
                    break;

                case 3: 
                    newProcess = new DaemonProcess(
                        name,
                        (String) data.get("service"),
                        (int) data.get("frequency")
                    );
                    break;

                case 4: 
                    newProcess = new NetworkProcess(
                        name,
                        (String) data.get("protocol"),
                        (int) data.get("port"),
                        (int) data.get("bandwidth")
                    );
                    break;

                case 5: 
                    newProcess = new SystemProcess(
                        name,
                        (int) data.get("priority"),
                        (int) data.get("memoryUsage")
                    );
                    break;

                case 6: 
                    newProcess = new BatchProcess(
                        name,
                        (int) data.get("tasksCount"),
                        (double) data.get("estimatedDuration")
                    );
                    break;

                case 7: 
                    newProcess = new InteractiveProcess(
                        name,
                        (String) data.get("userInterface"),
                        (int) data.get("responseTime")
                    );
                    break;
            }

            if (newProcess != null) {
                model.addProcess(newProcess);
                view.displayMessage("\nProceso creado exitosamente!");
                view.displayMessage("📌" + newProcess.toString());
            }
        } catch (Exception e) {
            view.displayMessage("Error al crear el proceso. Verifique los datos ingresados.");
        }
    }

    /**
     * Maneja la visualización de todos los procesos registrados.
     * 
     */
    private void handleListProcesses() {
        view.displayProcesses(model.getAllProcesses());
    }

    /**
     * Maneja la ejecución de un proceso específico.
     */
    private void handleExecuteProcess() {
        if (model.getProcessCount() == 0) {
            view.displayMessage("\nNo hay procesos registrados para ejecutar.");
            return;
        }

        view.displayProcesses(model.getAllProcesses());
        int pid = view.getPIDInput();

        if (!model.processExists(pid)) {
            view.displayMessage("No existe un proceso con el PID " + pid);
            return;
        }

        Process process = model.getProcess(pid);
        view.displayMessage("\n🔄 Ejecutando proceso...");
        view.displayMessage("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        if (process instanceof CPUProcess) {
            CPUProcess cpu = (CPUProcess) process;
            view.displayMessage("⚙️  Proceso CPU: " + cpu.getName());
            view.displayMessage("   Realizando " + cpu.getOperations() + " operaciones de cálculo intensivo...");
            view.displayMessage("   Tiempo de ejecución: " + cpu.getExecutionTime() + " segundos");
            view.displayMessage("   Estado: Utilizando núcleos del procesador al máximo");
        } else if (process instanceof IOProcess) {
            IOProcess io = (IOProcess) process;
            view.displayMessage("💾 Proceso I/O: " + io.getName());
            view.displayMessage("   Interactuando con dispositivo: " + io.getDevice());
            view.displayMessage("   Transfiriendo " + io.getDataTransferred() + " KB de datos...");
            view.displayMessage("   Estado: Esperando respuesta del dispositivo");
        } else if (process instanceof DaemonProcess) {
            DaemonProcess daemon = (DaemonProcess) process;
            view.displayMessage("🔧 Proceso Daemon: " + daemon.getName());
            view.displayMessage("   Servicio: " + daemon.getService());
            view.displayMessage("   Ejecutándose en segundo plano cada " + daemon.getFrequency() + " segundos");
            view.displayMessage("   Estado: Monitoreando continuamente");
        } else if (process instanceof NetworkProcess) {
            NetworkProcess net = (NetworkProcess) process;
            view.displayMessage("🌐 Proceso de Red: " + net.getName());
            view.displayMessage("   Protocolo: " + net.getProtocol() + " | Puerto: " + net.getPort());
            view.displayMessage("   Ancho de banda: " + net.getBandwidth() + " Mbps");
            view.displayMessage("   Estado: Transmitiendo datos por la red");
        } else if (process instanceof SystemProcess) {
            SystemProcess sys = (SystemProcess) process;
            view.displayMessage("⚡ Proceso de Sistema: " + sys.getName());
            view.displayMessage("   Prioridad: " + sys.getPriority() + "/10");
            view.displayMessage("   Uso de memoria: " + sys.getMemoryUsage() + " MB");
            view.displayMessage("   Estado: Ejecutándose con alta prioridad");
        } else if (process instanceof BatchProcess) {
            BatchProcess batch = (BatchProcess) process;
            view.displayMessage("📦 Proceso Batch: " + batch.getName());
            view.displayMessage("   Procesando " + batch.getTasksCount() + " tareas secuencialmente...");
            view.displayMessage("   Duración estimada: " + batch.getEstimatedDuration() + " minutos");
            view.displayMessage("   Estado: Procesamiento por lotes en curso");
        } else if (process instanceof InteractiveProcess) {
            InteractiveProcess interactive = (InteractiveProcess) process;
            view.displayMessage("🖱️  Proceso Interactivo: " + interactive.getName());
            view.displayMessage("   Interfaz: " + interactive.getUserInterface());
            view.displayMessage("   Tiempo de respuesta: " + interactive.getResponseTime() + " ms");
            view.displayMessage("   Estado: Esperando interacción del usuario");
        }

        model.executeProcess(pid);
        view.displayMessage("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        view.displayMessage("✅ Proceso completado exitosamente\n");
    }

    /**
     * Maneja la ejecución de todos los procesos.
     */
    private void handleExecuteAll() {
        if (model.getProcessCount() == 0) {
            view.displayMessage("\n No hay procesos registrados para ejecutar.");
            return;
        }

        view.displayMessage("\nEjecutando todos los procesos del sistema...");
        view.displayMessage("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        int count = 1;
        for (Process process : model.getAllProcesses()) {
            view.displayMessage("\n[" + count + "/" + model.getProcessCount() + "] Ejecutando: " + process.getName() + " (PID: " + process.getPid() + ")");
            
            if (process instanceof CPUProcess) {
                CPUProcess cpu = (CPUProcess) process;
                view.displayMessage("   ⚙️  CPU - " + cpu.getOperations() + " operaciones | " + cpu.getExecutionTime() + "s");
            } else if (process instanceof IOProcess) {
                IOProcess io = (IOProcess) process;
                view.displayMessage("   💾 I/O - Dispositivo: " + io.getDevice() + " | " + io.getDataTransferred() + " KB");
            } else if (process instanceof DaemonProcess) {
                DaemonProcess daemon = (DaemonProcess) process;
                view.displayMessage("   🔧 Daemon - Servicio: " + daemon.getService());
            } else if (process instanceof NetworkProcess) {
                NetworkProcess net = (NetworkProcess) process;
                view.displayMessage("   🌐 Network - " + net.getProtocol() + ":" + net.getPort());
            } else if (process instanceof SystemProcess) {
                SystemProcess sys = (SystemProcess) process;
                view.displayMessage("   ⚡ System - Prioridad: " + sys.getPriority() + "/10");
            } else if (process instanceof BatchProcess) {
                BatchProcess batch = (BatchProcess) process;
                view.displayMessage("   📦 Batch - " + batch.getTasksCount() + " tareas");
            } else if (process instanceof InteractiveProcess) {
                InteractiveProcess interactive = (InteractiveProcess) process;
                view.displayMessage("   🖱️  Interactive - " + interactive.getUserInterface());
            }
            
            count++;
        }

        model.executeAllProcesses();
        view.displayMessage("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        view.displayMessage("✅ Todos los procesos han sido ejecutados (" + model.getProcessCount() + " total)\n");
    }

    /**
     * Maneja la eliminación de un proceso.
     */
    private void handleDeleteProcess() {
        if (model.getProcessCount() == 0) {
            view.displayMessage("\n⚠️  No hay procesos registrados para eliminar.");
            return;
        }

        view.displayProcesses(model.getAllProcesses());
        int pid = view.getPIDInput();

        if (model.removeProcess(pid)) {
            view.displayMessage("proceso con PID " + pid + " eliminado exitosamente.");
        } else {
            view.displayMessage(" No se encontró un proceso con el PID " + pid);
        }
    }

    /**
     * Maneja la salida del programa.
     */
    private void handleExit() {
        view.displayMessage("\n cerrando el sistema operativo...");
        running = false;
    }
}