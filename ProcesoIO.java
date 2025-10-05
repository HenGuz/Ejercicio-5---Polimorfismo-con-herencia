/**
 * Autor: Henry Guzmán
 * Fecha: 03/10/2025
 * Descripción: Ejercicio No. 5 - Poliformismo con Herencia
 * Curso: Programación orientada a objetos
 */
public class ProcesoIO extends Proceso{
    /**
     * Atributos
     */
    private String dispositivo;
    private String tipoOperacion;
    private int velocidadTransferencia;
    private boolean bloqueado;

    /**
     * Constructores
     */
    public ProcesoIO(){
        super();
        this.dispositivo = "";
        this.tipoOperacion = "";
        this.velocidadTransferencia = 0;
        this.bloqueado = false;
    }

    public ProcesoIO(int pid, String nombre, String dispositivo, String tipoOperacion, int velocidadTransferencia){
        super(pid, nombre);
        this.dispositivo = dispositivo;
        this.tipoOperacion = tipoOperacion;
        this.velocidadTransferencia = Math.max(0, velocidadTransferencia);
        this.bloqueado = false;
    }

    /**
     * Getters y setters
     */
    public String getDispositivo(){
        return dispositivo;
    }
    public void setDispositivo(String dispositivo) {
        this.dispositivo = dispositivo;
    }

    public String getTipoOperacion() {
        return tipoOperacion;
    }
    public void setTipoOperacion(String tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    public int getVelocidadTransferencia() {
        return velocidadTransferencia;
    }
    public void setVelocidadTransferencia(int velocidadTransferencia) {
        this.velocidadTransferencia = Math.max(0, velocidadTransferencia);
    }

    public boolean isBloqueado(){
        return bloqueado;
    }
    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    /**
     * Simula la ejecución del proceso I/O; si está bloqueado pasa a Suspendido.
     * No devuelve valor.
     */
    @Override
    public void ejecutar(){
        if (!"Terminado".equals(this.estado)){
            if (!bloqueado) {
                this.estado = "Ejecutando";
                this.estado = "Listo";
            } else {
                this.estado = "Suspendido";
            }
        }
    }

    /**
     * Marca el proceso I/O como bloqueado.
     * No devuelve valor.
     */
    public void bloquear(){
        this.bloqueado = true;
    }

    /**
     * Desbloquea el proceso I/O y lo pone en estado Listo si no está terminado.
     * No devuelve valor.
     */
    public void desbloquear(){
        this.bloqueado = false;
        if (!"Terminado".equals(this.estado)) {
            this.estado = "Listo";
        }
    }

    @Override
    public String toString(){
        return super.toString()
            + String.format(" - Tipo: I/O - Dispositivo: %s - Operación: %s - Vel: %d KB/s - Bloqueado: %s",
                dispositivo, tipoOperacion, velocidadTransferencia, bloqueado ? "Sí" : "No");
    }
}
