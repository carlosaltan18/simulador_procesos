package model;

/**
 * Representa un proceso daemon que se ejecuta en segundo plano.
 * Estos procesos brindan servicios continuos como registro de eventos,
 * monitoreo o gestión de recursos.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class DaemonProcess extends Process {
    private String service;
    private int frequency;

    /**
     * Constructor que crea un proceso daemon.
     * 
     * @param name nombre del proceso
     * @param service servicio que brinda el daemon
     * @param frequency frecuencia de ejecución en segundos
     */
    public DaemonProcess(String name, String service, int frequency) {
        super(name);
        this.service = service;
        this.frequency = frequency;
    }

    /**
     * Ejecuta el proceso daemon, simulando servicios en segundo plano.
     */
    @Override
    public void execute() {
    }

    /**
     * Obtiene el servicio que brinda el daemon.
     * 
     * @return nombre del servicio
     */
    public String getService() {
        return service;
    }

    /**
     * Obtiene la frecuencia de ejecución del daemon.
     * 
     * @return frecuencia en segundos
     */
    public int getFrequency() {
        return frequency;
    }

    /**
     * Representación en cadena del proceso daemon con su información específica.
     * 
     * @return cadena con información detallada del proceso
     */
    @Override
    public String toString() {
        return super.toString() + 
               " | Servicio: " + service + 
               " | Frecuencia: cada " + frequency + " segundos";
    }
}