package model;

/**
 * Representa un proceso que gestiona comunicaciones de red.
 * Estos procesos manejan protocolos, puertos y ancho de banda
 * para transmisión de datos a través de la red.
 * 
 * @author Carlos Altán
 * @since 2025-10-6
 */
public class NetworkProcess extends Process {
    private String protocol;
    private int port;
    private int bandwidth;

    /**
     * Constructor que crea un proceso de red.
     * 
     * @param name nombre del proceso
     * @param protocol protocolo de red utilizado (ej: TCP, UDP, HTTP)
     * @param port puerto de comunicación
     * @param bandwidth ancho de banda en Mbps
     */
    public NetworkProcess(String name, String protocol, int port, int bandwidth) {
        super(name);
        this.protocol = protocol;
        this.port = port;
        this.bandwidth = bandwidth;
    }

    /**
     * Ejecuta el proceso de red, simulando comunicaciones.
     */
    @Override
    public void execute() {
    }

    /**
     * Obtiene el protocolo de red del proceso.
     * 
     * @return nombre del protocolo
     */
    public String getProtocol() {
        return protocol;
    }

    /**
     * Obtiene el puerto de comunicación.
     * 
     * @return número de puerto
     */
    public int getPort() {
        return port;
    }

    /**
     * Obtiene el ancho de banda utilizado.
     * 
     * @return ancho de banda en Mbps
     */
    public int getBandwidth() {
        return bandwidth;
    }

    /**
     * Representación en cadena del proceso de red con su información específica.
     * 
     * @return cadena con información detallada del proceso
     */
    @Override
    public String toString() {
        return super.toString() + 
               " | Protocolo: " + protocol + 
               " | Puerto: " + port + 
               " | Ancho de banda: " + bandwidth + " Mbps";
    }
}