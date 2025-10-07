package model;

/**
 * Representa un proceso que interactúa con dispositivos de entrada/salida.
 * Estos procesos pasan tiempo bloqueados esperando respuestas de
 * dispositivos como disco, teclado o red.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class IOProcess extends Process {
    private String device;
    private int dataTransferred;

    /**
     * Constructor que crea un proceso de I/O.
     * 
     * @param name nombre del proceso
     * @param device dispositivo de entrada/salida (ej: disco, teclado, red)
     * @param dataTransferred cantidad de datos transferidos en KB
     */
    public IOProcess(String name, String device, int dataTransferred) {
        super(name);
        this.device = device;
        this.dataTransferred = dataTransferred;
    }

    /**
     * Ejecuta el proceso de I/O, simulando interacciones con dispositivos.
     */
    @Override
    public void execute() {
    }

    /**
     * Obtiene el dispositivo asociado al proceso.
     * 
     * @return nombre del dispositivo
     */
    public String getDevice() {
        return device;
    }

    /**
     * Obtiene la cantidad de datos transferidos.
     * 
     * @return datos transferidos en KB
     */
    public int getDataTransferred() {
        return dataTransferred;
    }

    /**
     * Representación en cadena del proceso I/O con su información específica.
     * 
     * @return cadena con información detallada del proceso
     */
    @Override
    public String toString() {
        return super.toString() + 
               " | Dispositivo: " + device + 
               " | Datos transferidos: " + dataTransferred + " KB";
    }
}