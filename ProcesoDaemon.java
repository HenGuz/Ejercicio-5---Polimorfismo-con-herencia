/**
 * Autor: Henry Guzmán
 * Fecha: 03/10/2025
 * Descripción: Ejercicio No. 5 - Poliformismo con Herencia
 * Curso: Programación orientada a objetos
 */
public class ProcesoDaemon extends Proceso{
    /**
     * Atributos
     */
    private String servicio;
    private int intervaloMonitoreo;
    private boolean siempreActivo;
    private String nivelPrioridad;

    /**
     * Constructores
     */
    public ProcesoDaemon(){
        super();
        this.servicio = "";
        this.intervaloMonitoreo = 0;
        this.siempreActivo = true;
        this.nivelPrioridad = "";
        if (siempreActivo) {
            this.estado = "Listo";
        }
    }

    public ProcesoDaemon(int pid, String nombre, String servicio, int intervaloMonitoreo, boolean siempreActivo, String nivelPrioridad){
        super(pid, nombre);
        this.servicio = servicio;
        this.intervaloMonitoreo = Math.max(0, intervaloMonitoreo);
        this.siempreActivo = siempreActivo;
        this.nivelPrioridad = nivelPrioridad;
        if (siempreActivo) {
            this.estado = "Listo";
        }
    }

    /**
     * Getters y setters
     */
    public String getServicio(){
        return servicio;
    }
    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public int getIntervaloMonitoreo() {
        return intervaloMonitoreo;
    }
    public void setIntervaloMonitoreo(int intervaloMonitoreo) {
        this.intervaloMonitoreo = Math.max(0, intervaloMonitoreo);
    }

    public boolean isSiempreActivo() {
        return siempreActivo;
    }

    public void setSiempreActivo(boolean siempreActivo) {
        this.siempreActivo = siempreActivo;
    }

    public String getNivelPrioridad() {
        return nivelPrioridad;
    }
    public void setNivelPrioridad(String nivelPrioridad) {
        this.nivelPrioridad = nivelPrioridad;
    }

    /**
     * Simula la ejecución del daemon cambiando su estado a Ejecutando y luego a Listo.
     * No devuelve valor.
     */
    @Override
    public void ejecutar(){
        if (!"Terminado".equals(this.estado)){
            this.estado = "Ejecutando";
            this.estado = "Listo";
        }
    }

    /**
     * Método que simula monitoreo; no devuelve valor.
     */
    public void monitorear(){
        if (!"Terminado".equals(this.estado)){
        }
    }

    /**
     * Cambia el intervalo de monitoreo del daemon.
     * @param nuevoIntervalo intervalo en segundos
     */
    public void cambiarIntervalo(int nuevoIntervalo){
        this.intervaloMonitoreo = Math.max(0, nuevoIntervalo);
    }

    @Override
    public String toString(){
        return super.toString()
            + String.format(" - Tipo: Daemon - Servicio: %s - Intervalo: %ds - SiempreActivo: %s - Prioridad: %s",
                servicio, intervaloMonitoreo, siempreActivo ? "Sí" : "No", nivelPrioridad);
    }
}
